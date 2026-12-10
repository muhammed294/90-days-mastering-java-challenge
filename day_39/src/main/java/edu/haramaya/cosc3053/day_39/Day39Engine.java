package edu.haramaya.cosc3053.day_39;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Day39Engine {

    public static void main(String[] args) throws IOException, SQLException {
        // TODO 39.1: Initialize core components for SQL Refresher & Database Schema Setup
        // TODO 39.2: Execute task logic and validate invariants
        // TODO 39.3: Output confirmation results
        System.out.println("=== DAY 39: SQL REFRESHER & DATABASE SCHEMA SETUP ===");
        System.out.println("Execution Completed Successfully.");

        // 39.1: open an in-memory database and run the DDL script
        try (Connection connection = DriverManager.getConnection("jdbc:h2:mem:day39");
             Statement st = connection.createStatement()) {

            System.out.println("DDL statements executed: " + runScript(st));

            // 39.3: ask the database to describe itself
            List<String> tables = new ArrayList<>();
            try (ResultSet rs = st.executeQuery(
                    "SELECT TABLE_NAME FROM INFORMATION_SCHEMA.TABLES "
                            + "WHERE TABLE_SCHEMA = 'PUBLIC' ORDER BY TABLE_NAME")) {
                while (rs.next()) {
                    tables.add(rs.getString(1));
                }
            }
            System.out.println("Tables created: " + tables);
            System.out.println("STUDENT columns: " + count(st,
                    "SELECT COUNT(*) FROM INFORMATION_SCHEMA.COLUMNS "
                            + "WHERE TABLE_SCHEMA = 'PUBLIC' AND TABLE_NAME = 'STUDENT'"));
            System.out.println("Foreign keys: " + count(st,
                    "SELECT COUNT(*) FROM INFORMATION_SCHEMA.TABLE_CONSTRAINTS "
                            + "WHERE CONSTRAINT_SCHEMA = 'PUBLIC' AND CONSTRAINT_TYPE = 'FOREIGN KEY'"));

            // 39.2: valid sample rows (parents first, then children)
            int rows = 0;
            rows += st.executeUpdate("INSERT INTO department (dept_name) "
                    + "VALUES ('Computer Science'), ('Information Systems')");
            rows += st.executeUpdate("INSERT INTO student (student_id, full_name, dept_id, gpa) "
                    + "VALUES ('S101', 'Abebe', 1, 3.85), ('S102', 'Kebede', 2, 3.20)");
            rows += st.executeUpdate("INSERT INTO course (course_code, title, credit_hours) "
                    + "VALUES ('COSC3053', 'Java Programming', 3)");
            rows += st.executeUpdate("INSERT INTO enrollment (student_id, course_code) "
                    + "VALUES ('S101', 'COSC3053'), ('S102', 'COSC3053')");
            System.out.println("Sample rows inserted: " + rows);

            // 39.2: six invalid statements: the database must reject every one
            expectRejected(st, "NOT NULL (student without a name)",
                    "INSERT INTO student (student_id, full_name, dept_id) VALUES ('S103', NULL, 1)");
            expectRejected(st, "UNIQUE (duplicate department name)",
                    "INSERT INTO department (dept_name) VALUES ('Computer Science')");
            expectRejected(st, "PRIMARY KEY (duplicate student ID)",
                    "INSERT INTO student (student_id, full_name, dept_id) VALUES ('S101', 'Copy', 1)");
            expectRejected(st, "CHECK (GPA of 5.00)",
                    "INSERT INTO student (student_id, full_name, dept_id, gpa) VALUES ('S104', 'Sara', 1, 5.00)");
            expectRejected(st, "FOREIGN KEY (unknown department)",
                    "INSERT INTO student (student_id, full_name, dept_id) VALUES ('S105', 'Almaz', 99)");
            expectRejected(st, "FOREIGN KEY (delete a department that has students)",
                    "DELETE FROM department WHERE dept_id = 1");

            // 39.3: nothing bad got in, and the tables are connected
            System.out.println("Students after the bad statements: "
                    + count(st, "SELECT COUNT(*) FROM student"));
            try (ResultSet rs = st.executeQuery(
                    "SELECT s.full_name, d.dept_name, c.title "
                            + "FROM student s "
                            + "JOIN department d ON s.dept_id = d.dept_id "
                            + "JOIN enrollment e ON e.student_id = s.student_id "
                            + "JOIN course c ON c.course_code = e.course_code "
                            + "ORDER BY s.student_id")) {
                while (rs.next()) {
                    System.out.println(rs.getString("full_name") + " | "
                            + rs.getString("dept_name") + " | " + rs.getString("title"));
                }
            }
        }
    }

    // reads schema.sql from the resources folder and runs each statement
    private static int runScript(Statement st) throws IOException, SQLException {
        String script;
        try (InputStream in = Day39Engine.class.getResourceAsStream("schema.sql")) {
            if (in == null) {
                throw new IOException("schema.sql not found");
            }
            script = new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }

        int executed = 0;
        for (String part : script.split(";")) {
            // remove the comment lines, then run what is left
            String sql = part.lines()
                    .filter(line -> !line.trim().startsWith("--"))
                    .collect(Collectors.joining("\n"))
                    .trim();
            if (!sql.isEmpty()) {
                st.execute(sql);
                executed++;
            }
        }
        return executed;
    }

    // runs a query that returns one number
    private static int count(Statement st, String sql) throws SQLException {
        try (ResultSet rs = st.executeQuery(sql)) {
            rs.next();
            return rs.getInt(1);
        }
    }

    // a statement that breaks a rule must be rejected by the database
    private static void expectRejected(Statement st, String label, String sql) {
        try {
            st.executeUpdate(sql);
            System.out.println("NOT rejected (problem!): " + label);
        } catch (SQLException e) {
            System.out.println("Rejected: " + label
                    + " -> SQLState class " + e.getSQLState().substring(0, 2));
        }
    }
}