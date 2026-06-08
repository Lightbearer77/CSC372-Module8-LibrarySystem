// Inventory.java
// Manages the library's book collections using two ArrayLists:
//   mainInventory   – books currently available for borrowing
//   lendingInventory – books currently checked out
//
// Provides methods to add, borrow, return, search, and display books.
// Helper methods handle ID lookups and edge-case checks so the caller
// (Main.java) stays clean and readable.
//
// @author Connor (Lightbearer77)
// Course: CSC372 – Module 8 Portfolio Project

import java.util.ArrayList;
import java.util.List;

public class Inventory {

    // -------------------------------------------------------------------------
    // Data structures
    // -------------------------------------------------------------------------

    private final ArrayList<Book> mainInventory;    // available books
    private final ArrayList<Book> lendingInventory; // currently borrowed books

    // -------------------------------------------------------------------------
    // Constructor
    // -------------------------------------------------------------------------

    /** Creates an empty inventory with no books in either list. */
    public Inventory() {
        mainInventory    = new ArrayList<>();
        lendingInventory = new ArrayList<>();
    }

    // -------------------------------------------------------------------------
    // Core operations
    // -------------------------------------------------------------------------

    /**
     * Adds a new Book object to the main inventory.
     *
     * @param book the Book to add
     */
    public void addBook(Book book) {
        mainInventory.add(book);
        System.out.println("Book added to the library.");
    }

    /**
     * Moves a book from the main inventory to the lending inventory.
     * Displays an appropriate message if the book is unavailable or not found.
     *
     * @param id the unique ID of the book to borrow
     */
    public void borrowBook(int id) {
        Book target = findInMain(id);

        if (target == null) {
            // Check whether it's already on loan vs. simply unknown
            if (findInLending(id) != null) {
                System.out.println("That book is already borrowed and not currently available.");
            } else {
                System.out.println("Book not found in the library.");
            }
            return;
        }

        mainInventory.remove(target);
        lendingInventory.add(target);
        System.out.println("Book successfully borrowed.");
    }

    /**
     * Moves a book from the lending inventory back to the main inventory.
     * Displays an error if the book is not currently on loan.
     *
     * @param id the unique ID of the book to return
     */
    public void returnBook(int id) {
        // Guard: nothing has been lent out yet
        if (lendingInventory.isEmpty()) {
            System.out.println("No books are currently borrowed.");
            return;
        }

        Book target = findInLending(id);

        if (target == null) {
            System.out.println("That book ID is not in the lending list. Cannot return it.");
            return;
        }

        lendingInventory.remove(target);
        mainInventory.add(target);
        System.out.println("Book successfully returned.");
    }

    /**
     * Iterates over the main inventory and prints each book's details
     * using {@link Book#printBookInfo()}.
     */
    public void printAll() {
        if (mainInventory.isEmpty()) {
            System.out.println("No books are currently available in the library.");
            return;
        }

        System.out.println("\nAll Books in Main Inventory (" + mainInventory.size() + " total):");
        System.out.println("-".repeat(110));
        for (Book b : mainInventory) {
            b.printBookInfo();
        }
        System.out.println("-".repeat(110));
    }

    /**
     * Searches the main inventory for books whose title contains the given
     * query string (case-insensitive, partial matches accepted).
     *
     * @param title the search string (full or partial title)
     * @return a List of matching Book objects; empty if none found
     */
    public List<Book> searchByTitle(String title) {
        List<Book> results = new ArrayList<>();
        String query = title.toLowerCase();

        for (Book b : mainInventory) {
            if (b.getTitle().toLowerCase().contains(query)) {
                results.add(b);
            }
        }
        return results;
    }

    // -------------------------------------------------------------------------
    // Helper / utility methods
    // -------------------------------------------------------------------------

    /**
     * Returns the number of books currently available in the main inventory.
     *
     * @return count of available books
     */
    public int getMainInventoryCount() {
        return mainInventory.size();
    }

    /**
     * Returns the number of books currently on loan.
     *
     * @return count of borrowed books
     */
    public int getLendingInventoryCount() {
        return lendingInventory.size();
    }

    /**
     * Checks whether a given ID already exists in either inventory list.
     * Used by Main.java to prevent duplicate IDs before adding a book.
     *
     * @param id the ID to check
     * @return true if the ID is already in use
     */
    public boolean idExists(int id) {
        return findInMain(id) != null || findInLending(id) != null;
    }

    // Searches the main inventory for a book by ID; returns null if not found.
    private Book findInMain(int id) {
        for (Book b : mainInventory) {
            if (b.getId() == id) return b;
        }
        return null;
    }

    // Searches the lending inventory for a book by ID; returns null if not found.
    private Book findInLending(int id) {
        for (Book b : lendingInventory) {
            if (b.getId() == id) return b;
        }
        return null;
    }
}
