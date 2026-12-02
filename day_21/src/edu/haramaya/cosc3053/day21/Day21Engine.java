package edu.haramaya.cosc3053.day21;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Day21Engine {
    public static void main(String[] args) throws IOException {
        System.out.println("=== DAY 21: CHARACTER STREAMS — BUFFEREDREADER & BUFFEREDWRITER ===");

        // 21.1: a temp file and some lines of text
        File file = File.createTempFile("day21-", ".txt");
        String[] lines = {"Hello Haramaya", "Day 21 Java", "Buffered Streams"};

        // 21.2: write the lines
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            for (String line : lines) {
                writer.write(line);
                writer.newLine();
            }
        }
        System.out.println("Lines Written: " + lines.length);

        // read the lines back, one at a time (readLine() returns null at the end)
        int count = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                count++;
                System.out.println("Line " + count + ": " + line);
            }
        }
        System.out.println("Lines Read: " + count);

        // 21.3: clean up and confirm
        System.out.println("Deleted: " + file.delete());

        System.out.println("Execution Completed Successfully.");

    }
}