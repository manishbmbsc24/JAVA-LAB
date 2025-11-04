class Book {
    String title, author;
    double price;

    Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    void display() {
        System.out.println("Title: " + this.title + ", Author: " + this.author + ", Price: " + this.price);
    }
}

public class Lab1_BookDemo {
    public static void main(String[] args) {
        Book b1 = new Book("Java Basics", "James Gosling", 499.0);
        b1.display();
    }
}
