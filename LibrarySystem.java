class Book {
    int bookId;
    String bookName;
    boolean issued;

    Book(int id, String name) {
        bookId = id;
        bookName = name;
        issued = false;
    }

    void issueBook() {
        if (!issued) {
            issued = true;
            System.out.println(bookName + " issued successfully.");
        } else {
            System.out.println(bookName + " is already issued.");
        }
    }

    void returnBook() {
        if (issued) {
            issued = false;
            System.out.println(bookName + " returned successfully.");
        } else {
            System.out.println(bookName + " was not issued.");
        }
    }

    void status() {
        System.out.println(bookId + " - " + bookName +
                (issued ? " [Issued]" : " [Available]"));
    }
}

public class LibrarySystem {
    public static void main(String[] args) {

        Book b1 = new Book(101, "Operating System");
        Book b2 = new Book(102, "Computer Networks");

        b1.status();
        b2.status();

        System.out.println();

        b1.issueBook();
        b1.issueBook();

        System.out.println();

        b1.returnBook();
        b1.returnBook();

        System.out.println();

        b1.status();
        b2.status();
    }
}