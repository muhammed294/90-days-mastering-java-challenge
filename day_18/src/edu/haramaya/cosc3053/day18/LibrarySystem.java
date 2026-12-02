package edu.haramaya.cosc3053.day18;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class LibrarySystem {

    // Custom checked exception (Day 10)
    static class LibraryException extends Exception {
        LibraryException(String msg) { super(msg); }
    }

    // Encapsulated domain class (Day 5) with a factory method
    static class Book {
        private final String isbn;
        private final String title;
        private final String author;
        private boolean borrowed;

        private Book(String isbn, String title, String author) {
            this.isbn = isbn;
            this.title = title;
            this.author = author;
        }

        // Factory method: validates before creating
        static Book of(String isbn, String title, String author) {
            if (isbn == null || isbn.isBlank() || title == null || title.isBlank()
                    || author == null || author.isBlank()) {
                throw new IllegalArgumentException("Book fields cannot be null or blank.");
            }
            return new Book(isbn, title, author);
        }

        String getIsbn() { return isbn; }
        String getTitle() { return title; }
        String getAuthor() { return author; }

        void borrow() throws LibraryException {
            if (borrowed) throw new LibraryException("Book already borrowed: " + title);
            borrowed = true;
        }

        void giveBack() throws LibraryException {
            if (!borrowed) throw new LibraryException("Book was not borrowed: " + title);
            borrowed = false;
        }
    }

    // Repository: an in-memory index of books (Day 13)
    static class Library {
        private final Map<String, Book> books = new HashMap<>();

        void register(Book book) throws LibraryException {
            if (books.containsKey(book.getIsbn())) {
                throw new LibraryException("Duplicate ISBN: " + book.getIsbn());
            }
            books.put(book.getIsbn(), book);
        }

        // Stream API search (Day 15)
        List<String> findTitlesByAuthor(String author) {
            return books.values().stream()
                    .filter(b -> b.getAuthor().equalsIgnoreCase(author))
                    .map(Book::getTitle)
                    .sorted()
                    .collect(Collectors.toList());
        }

        private Book find(String isbn) throws LibraryException {
            Book book = books.get(isbn);
            if (book == null) throw new LibraryException("Book not found: " + isbn);
            return book;
        }

        void borrow(String isbn) throws LibraryException { find(isbn).borrow(); }
        void giveBack(String isbn) throws LibraryException { find(isbn).giveBack(); }
    }

    public static void main(String[] args) {
        System.out.println("=== MILESTONE 1 CAPSTONE: LIBRARY MANAGEMENT SYSTEM ===");
        System.out.println("1. Book Registration ✅");
        System.out.println("2. Stream API Search ✅");
        System.out.println("3. Borrow / Return Invariants ✅");

        Library library = new Library();

        try {
            library.register(Book.of("B-1", "Java Basics", "Abebe"));
            library.register(Book.of("B-2", "Data Structures", "Kebede"));
            library.register(Book.of("B-3", "Advanced Java", "Abebe"));
            System.out.println("Registered 3 books.");

            System.out.println("Books by Abebe: " + library.findTitlesByAuthor("Abebe"));

            library.borrow("B-1");
            System.out.println("Borrowed B-1.");
            library.borrow("B-1"); // already borrowed -> exception
        } catch (LibraryException e) {
            System.out.println("Caught Expected Exception: " + e.getMessage());
        }

        try {
            library.giveBack("B-1");
            System.out.println("Returned B-1.");
            library.giveBack("B-1"); // not borrowed any more -> exception
        } catch (LibraryException e) {
            System.out.println("Caught Expected Exception: " + e.getMessage());
        }
    }
}