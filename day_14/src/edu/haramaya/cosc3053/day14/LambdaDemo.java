package edu.haramaya.cosc3053.day14;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class LambdaDemo {

    // Custom functional interface: exactly ONE abstract method
    @FunctionalInterface
    interface NumberCheck {
        boolean test(int n);
    }

    // TODO 14.1: Use java.util.function.Predicate<T> to filter list of numbers
    public static void main(String[] args) {
        List<Integer> nums = List.of(12, 45, 68, 23, 90, 11);
        Predicate<Integer> isEven = n -> n % 2 == 0;

        System.out.print("Even Numbers: ");
        nums.stream().filter(isEven).forEach(n -> System.out.print(n + " "));
        System.out.println();

        // 1. Custom functional interface with a lambda
        NumberCheck greaterThan50 = n -> n > 50;
        System.out.print("Greater Than 50: ");
        nums.stream().filter(n -> greaterThan50.test(n)).forEach(n -> System.out.print(n + " "));
        System.out.println();

        // 2. Function<T,R>: transform each number
        Function<Integer, Integer> doubleIt = n -> n * 2;
        System.out.print("Doubled: ");
        nums.stream().map(doubleIt).forEach(n -> System.out.print(n + " "));
        System.out.println();

        // 3. Consumer<T>: do an action on each number
        Consumer<Integer> printer = n -> System.out.print(n + " ");
        System.out.print("Consumer Print: ");
        nums.forEach(printer);
        System.out.println();
    }
}