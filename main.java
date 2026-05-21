import java.util.Scanner;

class Book {
    String title;
    String author;
    boolean available;

    Book(String t, String a) {
        title = t;
        author = a;
        available = true;
    }

    void displayBook() {
        System.out.println(title + " by " + author +
                (available ? " [Available]" : " [Issued]"));
    }
}

class Library {
    Book[] books = new Book[5];
    int count = 0;

    void addBook(Book b) {
        books[count] = b;
        count++;
    }

    void showBooks() {
        System.out.println("\nLibrary Books:");
        for (int i = 0; i < count; i++) {
            books[i].displayBook();
        }
    }

    void searchBook(String name) {
        boolean found = false;

        for (int i = 0; i < count; i++) {
            if (books[i].title.equalsIgnoreCase(name)) {
                System.out.println("\nBook Found:");
                books[i].displayBook();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Book not available.");
        }
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Library lib = new Library();

        lib.addBook(new Book("Java Basics", "James"));
        lib.addBook(new Book("Data Structures", "Mark"));
        lib.addBook(new Book("Python Guide", "John"));

        lib.showBooks();

        System.out.print("\nEnter book title to search: ");
        String search = sc.nextLine();

        lib.searchBook(search);
    }
}