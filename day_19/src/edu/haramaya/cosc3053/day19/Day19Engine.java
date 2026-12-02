package edu.haramaya.cosc3053.day19;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.stream.Stream;

public class Day19Engine {
    public static void main(String[] args) throws IOException {
        // TODO 19.1: Initialize core components for NIO.2 Path & Files Architecture
        // TODO 19.2: Execute task logic and validate invariants
        // TODO 19.3: Output confirmation results
        System.out.println("=== DAY 19: NIO.2 PATH & FILES ARCHITECTURE ===");
        System.out.println("Execution Completed Successfully.");

        // 19.1: Path basics
        Path root = Files.createTempDirectory("day19-");
        Path file = root.resolve("notes").resolve("java.txt");
        System.out.println("File Name: " + file.getFileName());
        System.out.println("Parent Name: " + file.getParent().getFileName());
        System.out.println("Normalized: " + Path.of("a/../b/c.txt").normalize());
        System.out.println("Relative: " + root.relativize(file));

        // 19.2: Files operations and invariants
        Files.createDirectories(file.getParent());
        Files.writeString(file, "Hello NIO.2");
        Files.writeString(root.resolve("readme.txt"), "Day 19");
        System.out.println("Exists: " + Files.exists(file));
        System.out.println("Size: " + Files.size(file) + " bytes");
        System.out.println("Content: " + Files.readString(file));

        // Walk the directory tree (Stream from Day 15)
        try (Stream<Path> tree = Files.walk(root)) {
            tree.filter(Files::isRegularFile)
                    .map(p -> root.relativize(p).toString())
                    .sorted()
                    .forEach(p -> System.out.println("Found: " + p));
        }

        // 19.3: Clean up (delete children before parents)
        try (Stream<Path> tree = Files.walk(root)) {
            tree.sorted(Comparator.reverseOrder()).forEach(p -> p.toFile().delete());
        }
        System.out.println("Cleaned Up: " + !Files.exists(root));
    }
}