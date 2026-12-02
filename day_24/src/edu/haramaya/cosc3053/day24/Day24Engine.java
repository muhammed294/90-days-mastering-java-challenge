package edu.haramaya.cosc3053.day24;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Day24Engine {
    public static void main(String[] args) throws IOException {
        System.out.println("=== DAY 24: FILE I/O SYNTHESIS — STREAMING CSV PROCESSOR ENGINE ===");

        // 24.1: create a temp CSV file with a header and four records
        Path file = Files.createTempFile("day24-", ".csv");
        Files.write(file, List.of(
                "name,dept,gpa",
                "Abebe,CS,3.85",
                "Kebede,IS,3.20",
                "Almaz,CS,3.90",
                "Sara,CS,3.40"
        ));

        // 24.2: count the records (every line except the header)
        try (Stream<String> lines = Files.lines(file)) {
            System.out.println("Records Read: " + (lines.count() - 1));
        }

        // read, filter, and transform the records
        List<String> matched;
        try (Stream<String> lines = Files.lines(file)) {
            matched = lines
                    .skip(1)                                         // skip the header
                    .map(line -> line.split(","))                    // cut into columns
                    .filter(cols -> cols.length == 3)                // ignore broken lines
                    .filter(cols -> cols[1].equals("CS"))            // keep CS only
                    .filter(cols -> Double.parseDouble(cols[2]) >= 3.5)  // keep GPA >= 3.5
                    .map(cols -> cols[0].toUpperCase() + " (" + cols[2] + ")")  // transform
                    .collect(Collectors.toList());
        }

        // 24.3: print results, clean up
        matched.forEach(m -> System.out.println("Matched: " + m));
        System.out.println("Matched Count: " + matched.size());
        System.out.println("Deleted: " + Files.deleteIfExists(file));

        System.out.println("Execution Completed Successfully.");

    }
}