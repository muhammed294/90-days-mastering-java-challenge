package edu.haramaya.cosc3053.day20;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Day20Engine {
    public static void main(String[] args) throws IOException {
        System.out.println("=== DAY 20: BYTE STREAMS — FILEINPUTSTREAM & FILEOUTPUTSTREAM ===");

        // 20.1: a temp file and some bytes (72 101 108 108 111 is "Hello", 255 is a raw byte)
        File file = File.createTempFile("day20-", ".bin");
        byte[] data = {72, 101, 108, 108, 111, (byte) 255};

        // 20.2: write the bytes
        try (FileOutputStream out = new FileOutputStream(file)) {
            out.write(data);
        }
        System.out.println("Bytes Written: " + data.length);
        System.out.println("File Size: " + file.length() + " bytes");

        // read one byte at a time (read() returns -1 at the end of the file)
        try (FileInputStream in = new FileInputStream(file)) {
            StringBuilder values = new StringBuilder();
            int b;
            while ((b = in.read()) != -1) {
                values.append(b).append(' ');
            }
            System.out.println("Bytes Read: " + values.toString().trim());
        }

        // read in chunks using a buffer array
        try (FileInputStream in = new FileInputStream(file)) {
            byte[] buffer = new byte[4];
            int count;
            while ((count = in.read(buffer)) != -1) {
                System.out.println("Chunk of " + count + " bytes");
            }
        }

        // 20.3: clean up and confirm
        System.out.println("Deleted: " + file.delete());

        System.out.println("Execution Completed Successfully.");

    }
}