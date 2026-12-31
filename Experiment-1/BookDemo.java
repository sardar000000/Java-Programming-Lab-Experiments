class Book {
    String title;
    String author;
    double price;

    // Default constructor
    Book() {
        title = "Unknown";
        author = "Unknown";
        price = 0.0;
    }

    // Parameterized constructor
    Book(String t) {
        title = t;
        author = "Not Specified";
        price = 0.0;
    }

    // Overloaded parameterized constructor
    Book(String t, String a, double p) {
        title = t;
        author = a;
        price = p;
    }

    // Display book details
    void display() {
        System.out.println("Title : " + title);
        System.out.println("Author : " + author);
        System.out.println("Price : " + price);
        System.out.println();
    }
}

// Driver class
class BookDemo {
    public static void main(String[] args) {

        // Object using default constructor
        Book b1 = new Book();

        // Object using one-parameter constructor
        Book b2 = new Book("Java Programming");

        // Object using three-parameter constructor
        Book b3 = new Book("Python Basics",
                           "James Gosling", 450.0);

        System.out.println("Book 1 - Default Constructor");
        b1.display();

        System.out.println("Book 2 - Parameterized Constructor");
        b2.display();

        System.out.println("Book 3 - Overloaded Constructor");
        b3.display();
    }
}
