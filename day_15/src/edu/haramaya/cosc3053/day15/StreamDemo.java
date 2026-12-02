package edu.haramaya.cosc3053.day15;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class StreamDemo {
    public record Student(String name, String dept, double gpa) {}

    public static void main(String[] args) {
        List<Student> roster = List.of(
                new Student("Abebe", "CS", 3.85),
                new Student("Kebede", "IS", 3.20),
                new Student("Almaz", "CS", 3.90)
        );

        // TODO 15.1: Calculate average GPA of CS department students using Stream API
        double avgGpa = roster.stream()
                .filter(s -> s.dept().equals("CS"))
                .mapToDouble(Student::gpa)
                .average()
                .orElse(0.0);

        System.out.printf("CS Average GPA: %.2f%n", avgGpa);

        // 1. filter + map + collect: names of CS students
        List<String> csNames = roster.stream()
                .filter(s -> s.dept().equals("CS"))
                .map(Student::name)
                .collect(Collectors.toList());
        System.out.println("CS Student Names: " + csNames);

        // 2. sorted + map + collect: names by GPA, highest first
        List<String> byGpa = roster.stream()
                .sorted(Comparator.comparingDouble(Student::gpa).reversed())
                .map(Student::name)
                .collect(Collectors.toList());
        System.out.println("By GPA (high to low): " + byGpa);

        // 3. Laziness: no terminal operation, so the filter never runs
        roster.stream().filter(s -> {
            System.out.println("Checking " + s.name());
            return true;
        });
        System.out.println("Lazy pipeline: nothing was checked above.");
    }
}