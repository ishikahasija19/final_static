
public class Book {

    public static String libraryName = "city library";
    String title;
    String author;
    final int isbn;

    Book(String title, String author, int isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
    }

    void displayDetails() {
        if (this instanceof Book) {
            System.out.println("Title: " + title);
            System.out.println("Author: " + author);
            System.out.println("ISBN: " + isbn);
        }
    }

    public static void displayLibraryName() {
        System.out.println("Library Name: " + libraryName);

    }

    public class main {

        public static void main(String[] args) {
            Book b1 = new Book("fundamentals of java", "Herbert Schildt", 12345);
            Book b2 = new Book("Python", "John Doe", 67890);

            b1.displayDetails();
            b2.displayDetails();
            Book.displayLibraryName();

        }
    }
}
