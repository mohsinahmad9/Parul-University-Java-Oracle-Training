/*Create a class named Book with the following private attributes.
Include getters and setters.

Include default and parameterized constructor.

The format for the parameterized constructor is

Public Book(int id, String name, String author, String publisher, int quantity)

Create a Main class and in the main method get the details of the books and store them in the linked hash set.

Display all the book details and search for a book name in the set.
*/
public class Book {
    private int id;
    private String name;
    private String author;
    private String publisher;
    private int quantity;

    // Default constructor
    public Book() {
    }

    // Parameterized constructor
    public Book(int id, String name, String author, String publisher, int quantity) {
        this.id = id;
        this.name = name;
        this.author = author;
        this.publisher = publisher;
        this.quantity = quantity;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}

import java.util.LinkedHashSet;
import java.util.Scanner;

public class MainBookSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        LinkedHashSet<Book> bookSet = new LinkedHashSet<>();

        // Read number of books
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        // Read book details
        for (int i = 0; i < n; i++) {
            int id = sc.nextInt();
            sc.nextLine(); // consume newline
            String name = sc.nextLine();
            String author = sc.nextLine();
            String publisher = sc.nextLine();
            int quantity = sc.nextInt();
            sc.nextLine(); // consume newline

            Book b = new Book(id, name, author, publisher, quantity);
            bookSet.add(b);
        }
        // Display all books
        System.out.println("Book Details:");
        for (Book b : bookSet) {
            System.out.println(b.getId() + " " + b.getName() + " " + b.getAuthor() + " " +
                               b.getPublisher() + " " + b.getQuantity());
        }
        // Search for a book by name
        String searchName = sc.nextLine();
        boolean found = false;

        for (Book b : bookSet) {
            if (b.getName().equalsIgnoreCase(searchName)) {
                System.out.println("Book Found:");
                System.out.println(b.getId() + " " + b.getName() + " " + b.getAuthor() + " " +
                                   b.getPublisher() + " " + b.getQuantity());
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Book not found");
        }

        sc.close();
    }
}