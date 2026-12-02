package edu.haramaya.cosc3053.day23;

public class Day23Engine {

    // 23.1: a resource that reports when it is opened and closed
    static class Resource implements AutoCloseable {
        private final String name;

        Resource(String name) {
            this.name = name;
            System.out.println("Opened " + name);
        }

        @Override
        public void close() {
            System.out.println("Closed " + name);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== DAY 23: TRY-WITH-RESOURCES & AUTOCLOSEABLE RESOURCE SAFETY ===");

        // 23.2: normal run with two resources
        System.out.println("--- Normal run ---");
        try (Resource a = new Resource("A"); Resource b = new Resource("B")) {
            System.out.println("Working...");
        }

        // 23.2: run where the body throws an exception
        System.out.println("--- Run with an exception ---");
        try (Resource c = new Resource("C")) {
            throw new IllegalStateException("Something failed");
        } catch (IllegalStateException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        System.out.println("Execution Completed Successfully.");

    }
}