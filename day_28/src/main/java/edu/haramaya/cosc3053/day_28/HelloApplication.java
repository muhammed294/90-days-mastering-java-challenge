package edu.haramaya.cosc3053.day_28;

import javafx.application.Application;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.stage.Stage;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) {
        // 28.1: create the controls and the grid
        Label title = new Label("Student Registration Form");
        Label nameLabel = new Label("Name:");
        Label emailLabel = new Label("Email:");
        Label deptLabel = new Label("Department:");

        TextField nameField = new TextField();
        nameField.setPromptText("Full name");
        TextField emailField = new TextField();
        emailField.setPromptText("name@example.com");
        TextField deptField = new TextField();
        deptField.setPromptText("e.g. Computer Science");

        Button register = new Button("Register");
        register.setMaxWidth(Double.MAX_VALUE);   // let the button fill both columns

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));

        // 28.2: place nodes in cells: add(node, column, row)
        grid.add(title, 0, 0, 2, 1);              // column 0, row 0, spans 2 columns
        GridPane.setHalignment(title, HPos.CENTER);

        grid.add(nameLabel, 0, 1);
        grid.add(nameField, 1, 1);
        grid.add(emailLabel, 0, 2);
        grid.add(emailField, 1, 2);
        grid.add(deptLabel, 0, 3);
        grid.add(deptField, 1, 3);

        grid.add(register, 0, 4, 2, 1);           // column 0, row 4, spans 2 columns

        // column 1 grows when the window grows
        ColumnConstraints labelColumn = new ColumnConstraints();
        ColumnConstraints fieldColumn = new ColumnConstraints();
        fieldColumn.setHgrow(Priority.ALWAYS);
        grid.getColumnConstraints().addAll(labelColumn, fieldColumn);

        Scene scene = new Scene(grid, 450, 280);
        stage.setTitle("Day 28: GridPane Form");
        stage.setScene(scene);
        stage.show();

        // 28.3: confirm the cell positions
        System.out.println("Title: column " + GridPane.getColumnIndex(title)
                + ", row " + GridPane.getRowIndex(title)
                + ", spans " + GridPane.getColumnSpan(title) + " columns");
        System.out.println("Name field: column " + GridPane.getColumnIndex(nameField)
                + ", row " + GridPane.getRowIndex(nameField));
        System.out.println("Button: column " + GridPane.getColumnIndex(register)
                + ", row " + GridPane.getRowIndex(register)
                + ", spans " + GridPane.getColumnSpan(register) + " columns");
        System.out.println("Grid children: " + grid.getChildren().size());
        System.out.println("Grid size: " + grid.getColumnCount() + " columns x " + grid.getRowCount() + " rows");
    }

    public static void main(String[] args) {
        // TODO 28.1: Initialize core components for Grid Layout Panes — GridPane 2D Matrix Form Layouts
        // TODO 28.2: Execute task logic and validate invariants
        // TODO 28.3: Output confirmation results
        System.out.println("=== DAY 28: GRID LAYOUT PANES — GRIDPANE 2D MATRIX FORM LAYOUTS ===");
        System.out.println("Execution Completed Successfully.");

        launch(args);
    }
}