// Book.java
// Represents a single book in the library system.
// Stores five attributes: a unique ID, title, author, ISBN, and page count.
// Provides a default constructor, a parameterized constructor, full
// getters/setters, and a printBookInfo() method for formatted display.
//
// @author Connor (Lightbearer77)
// Course: CSC372 – Module 8 Portfolio Project

public class Book {

    // -------------------------------------------------------------------------
    // Fields (all private for encapsulation)
    // -------------------------------------------------------------------------

    private int    id;       // unique identifier for this book
    private String title;    // book title
    private String author;   // book author
    private String isbn;     // ISBN number (stored as String to preserve leading zeros)
    private int    pages;    // total number of pages

    // -------------------------------------------------------------------------
    // Constructors
    // -------------------------------------------------------------------------

    /** Default constructor — creates a Book with placeholder values. */
    public Book() {
        this.id     = 0;
        this.title  = "";
        this.author = "";
        this.isbn   = "";
        this.pages  = 0;
    }

    /**
     * Parameterized constructor — initializes all five fields at once.
     *
     * @param id     unique book identifier
     * @param title  book title
     * @param author book author
     * @param isbn   ISBN number
     * @param pages  total page count
     */
    public Book(int id, String title, String author, String isbn, int pages) {
        this.id     = id;
        this.title  = title;
        this.author = author;
        this.isbn   = isbn;
        this.pages  = pages;
    }

    // -------------------------------------------------------------------------
    // Getters
    // -------------------------------------------------------------------------

    public int    getId()     { return id;     }
    public String getTitle()  { return title;  }
    public String getAuthor() { return author; }
    public String getIsbn()   { return isbn;   }
    public int    getPages()  { return pages;  }

    // -------------------------------------------------------------------------
    // Setters
    // -------------------------------------------------------------------------

    public void setId(int id)         { this.id     = id;     }
    public void setTitle(String title)  { this.title  = title;  }
    public void setAuthor(String author){ this.author = author; }
    public void setIsbn(String isbn)    { this.isbn   = isbn;   }
    public void setPages(int pages)     { this.pages  = pages;  }

    // -------------------------------------------------------------------------
    // Display
    // -------------------------------------------------------------------------

    /**
     * Prints a formatted summary of this book's information to the console.
     * Output is aligned for easy reading alongside other books in a list.
     */
    public void printBookInfo() {
        System.out.printf("  ID: %-5d | Title: %-30s | Author: %-20s | ISBN: %-15s | Pages: %d%n",
                id, title, author, isbn, pages);
    }
}
