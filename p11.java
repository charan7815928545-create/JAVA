// Book class
class Book {
    int bookId;
    String bookName;
    double price;

    // 1. Default Constructor
    Book() {
        bookId = 101;
        bookName = "Java Basics";
        price = 250.0;
    }

    // 2. Parameterized Constructor
    Book(int id, String name, double p) {
        bookId = id;
        bookName = name;
        price = p;
    }

    // 3. Overloaded Constructor
    Book(int id, String name) {
        bookId = id;
        bookName = name;
        price = 300.0;
    }

    // Method to display book details
    void display() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Price: " + price);
        System.out.println("----------------------");
    }
}

// Driver class
public class practice {
    public static void main(String[] args) {

        // Object using Default Constructor
        Book b1 = new Book();

        // Object using Parameterized Constructor
        Book b2 = new Book(102, "Python Programming", 450.0);

        // Object using Overloaded Constructor
        Book b3 = new Book(103, "C Programming");

        // Display details
        b1.display();
        b2.display();
        b3.display();
    }
}