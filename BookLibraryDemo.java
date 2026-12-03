class Book {
    private final int bookId;
    private final String title;
    private final String author;
    private final double price;
    private static int count;

    Book(int bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
        count++;
    }
    void display() {
        System.out.println("Book ID: " + bookId + " | Title: " + title
                + " | Author: " + author + " | Price: Rs. " + price);
    }
    boolean search(int id) { return bookId == id; }
    boolean search(String searchTitle) { return title.equalsIgnoreCase(searchTitle); }
    Book costlierBook(Book other) { return price >= other.price ? this : other; }
    static void totalBooks() { System.out.println("Total books created: " + count); }
}

public class BookLibraryDemo {
    public static void main(String[] args) {
        Book first = new Book(101, "Java Programming", "James Gosling", 550);
        Book second = new Book(102, "Data Structures", "Seymour Lipschutz", 450);
        Book third = new Book(103, "Python Basics", "Guido van Rossum", 600);
        System.out.println("Book details:");
        first.display(); second.display(); third.display();
        System.out.println("Search by ID 101: " + first.search(101));
        System.out.println("Search by title: " + second.search("Data Structures"));
        System.out.println("Costlier book:");
        first.costlierBook(third).display();
        Book.totalBooks();
    }
}
