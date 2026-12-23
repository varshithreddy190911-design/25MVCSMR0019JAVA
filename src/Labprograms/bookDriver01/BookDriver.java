package Labprograms.bookDriver01;

class Book{

    // instance variables
    int bookId;
    String bookNames;
    String author;
    double price;

    // 1 . Default counstructor
    Book(){
        bookId = 101;
        bookNames = "Unknown";
        author = "Unknown";
        price = 0.0;
    }

    // 2.parameterized constructor (4 parameters)
    Book(int bookId,String bookNames,String author,double price) {
        this.bookId = bookId;
        this.bookNames = bookNames;
        this.author = author;
        this.price = price;
    }
    // 3.overloaded constructor(2 parameters)
    Book(int bookId,String bookNames) {
        this.bookId = bookId;
        this.bookNames = bookNames;
        this.author = "Not Assigned";
        this.price = 0.0;
    }
    // 4 . overloaded constructor (3 parameters)
    Book(int bookId,String bookNames,String author) {
        this.bookId = bookId;
        this.bookNames = bookNames;
        this.author = author;
        this.price = 0.0;
    }
    // Disply method
    void display(){
        System.out.println("Book ID    :"+ bookId);
        System.out.println("Book Name  :"+ bookNames);
        System.out.println("Author     :"+ author);
        System.out.println("Price      :"+ price);
        System.out.println("......................................");
    }
}
public class BookDriver {
    public static void main(String[] args) {

        Book b1 = new Book();
        Book b2 = new Book(102,"JAVA programing","james Gosling",650.50);
        Book b3 = new Book(103,"Python programing");
        Book b4 = new Book(104,"Effective Java","Joshwa Bloch");

        // Display all objects
        b1.display();
        b2.display();
        b3.display();
        b4.display();

    }
}
