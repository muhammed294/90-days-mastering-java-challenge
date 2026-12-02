package edu.haramaya.cosc3053.day22;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class Day22Engine {

    // 22.1: a class that can be saved. The password is NOT saved (transient)
    static class User implements Serializable {
        private static final long serialVersionUID = 1L;

        private final String name;
        private final int age;
        private transient String password;

        User(String name, int age, String password) {
            this.name = name;
            this.age = age;
            this.password = password;
        }

        String describe() {
            return name + ", age " + age + ", password = " + password;
        }
    }

    public static void main(String[] args) throws IOException, ClassNotFoundException {
        // TODO 22.1: Initialize core components for Object Serialization & Transience
        // TODO 22.2: Execute task logic and validate invariants
        // TODO 22.3: Output confirmation results
        System.out.println("=== DAY 22: OBJECT SERIALIZATION & TRANSIENCE ===");
        System.out.println("Execution Completed Successfully.");

        User original = new User("Abebe", 20, "secret123");
        File file = File.createTempFile("day22-", ".ser");
        System.out.println("Original: " + original.describe());

        // 22.2: save the object (serialize)
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(file))) {
            out.writeObject(original);
        }
        System.out.println("File Created: " + (file.length() > 0));

        // load the object (deserialize)
        User restored;
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            restored = (User) in.readObject();
        }
        System.out.println("Restored: " + restored.describe());

        // 22.3: clean up and confirm
        System.out.println("Deleted: " + file.delete());
    }
}