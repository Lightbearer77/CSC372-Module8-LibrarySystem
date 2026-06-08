// Main.java
// Entry point for the Library Management System.
// Presents a menu-driven interface that lets the user:
//   1. Add a book to the library
//   2. Borrow a book (moves it to the lending list)
//   3. Return a book (moves it back to the main inventory)
//   4. Search for books by title (partial, case-insensitive)
//   5. Print all available books
//   6. Exit the program
//
// Exception handling (try…catch) is used throughout to guard against
// non-integer input and other invalid entries.
//
// @author Connor (Lightbearer77)
// Course: CSC372 – Module 8 Portfolio Project

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main {

    // Shared Scanner — opened once, closed on exit
    private static final Scanner scanner = new Scanner(System.in);
    private static final Inventory library = new Inventory();

    // -------------------------------------------------------------------------
    // Program entry point
    // -------------------------------------------------------------------------

    public static void main(String[] args) {
        System.out.println("=".repeat(55));
        System.out.println("      Welcome to the Library Management System");
        System.out.println("=".repeat(55));

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1  -> addBook();
                case 2  -> borrowBook();
                case 3  -> returnBook();
                case 4  -> searchByTitle();
                case 5  -> library.printAll();
                case 6  -> running = false;
                default -> System.out.println("Invalid option. Please enter a number between 1 and 6.");
            }
        }

        System.out.println("\nExiting the program. Goodbye!");
        scanner.close();
    }

    // -------------------------------------------------------------------------
    // Menu display
    // -------------------------------------------------------------------------

    private static void printMenu() {
        System.out.println("\n" + "-".repeat(55));
        System.out.println("  1. Add Book          3. Return Book      5. Print All Books");
        System.out.println("  2. Borrow Book        4. Search by Title  6. Exit");
        System.out.println("-".repeat(55));
    }

    // -------------------------------------------------------------------------
    // Menu action handlers
    // -------------------------------------------------------------------------

    /** Prompts the user for all five book fields and adds the book to the library. */
    private static void addBook() {
        System.out.println("\n-- Add a New Book --");

        int id;
        while (true) {
            id = readInt("  Enter book ID (must be unique): ");
            if (library.idExists(id)) {
                System.out.println("  That ID is already in use. Please enter a different ID.");
            } else {
                break;
            }
        }

        System.out.print("  Enter title:  ");
        String title = scanner.nextLine().trim();

        System.out.print("  Enter author: ");
        String author = scanner.nextLine().trim();

        System.out.print("  Enter ISBN:   ");
        String isbn = scanner.nextLine().trim();

        int pages = readInt("  Enter number of pages: ");

        Book newBook = new Book(id, title, author, isbn, pages);
        library.addBook(newBook);
    }

    /** Asks for a book ID and attempts to move it to the lending inventory. */
    private static void borrowBook() {
        System.out.println("\n-- Borrow a Book --");
        int id = readInt("  Enter the ID of the book to borrow: ");
        library.borrowBook(id);
    }

    /** Asks for a book ID and attempts to move it back to the main inventory. */
    private static void returnBook() {
        System.out.println("\n-- Return a Book --");
        int id = readInt("  Enter the ID of the book to return: ");
        library.returnBook(id);
    }

    /** Prompts for a title query, searches the inventory, and displays results. */
    private static void searchByTitle() {
        System.out.println("\n-- Search by Title --");
        System.out.print("  Enter title (or partial title) to search: ");
        String query = scanner.nextLine().trim();

        List<Book> results = library.searchByTitle(query);

        if (results.isEmpty()) {
            System.out.println("No matching book found.");
        } else {
            System.out.println("\n  Found " + results.size() + " result(s):");
            System.out.println("  " + "-".repeat(108));
            for (Book b : results) {
                b.printBookInfo();
            }
            System.out.println("  " + "-".repeat(108));
        }
    }

    // -------------------------------------------------------------------------
    // Input utilities
    // -------------------------------------------------------------------------

    /**
     * Repeatedly prompts the user until a valid integer is entered.
     * Uses try…catch to handle InputMismatchException from non-integer input.
     *
     * @param prompt the message shown to the user
     * @return the integer value entered by the user
     */
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = scanner.nextInt();
                scanner.nextLine(); // consume the trailing newline
                return value;
            } catch (InputMismatchException e) {
                scanner.nextLine(); // discard the bad input
                System.out.println("  Invalid input. Please enter a whole number.");
            }
        }
    }
}
