
import java.util.ArrayList;

public class Member {

    // Private data members
    private int memberId;
    private String name;
    private ArrayList<Book> borrowedBooks;

    // Constructor
    public Member(int memberId, String name) {
        this.memberId = memberId;
        this.name = name;
        this.borrowedBooks = new ArrayList<>();
    }

    // Getter methods
    public int getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public ArrayList<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    // Add a borrowed book
    public void borrowBook(Book book) {
        borrowedBooks.add(book);
    }

    // Remove a returned book
    public void returnBook(Book book) {
        borrowedBooks.remove(book);
    }

    // Display member details
    public void displayMember() {
        System.out.println("Member ID: " + memberId);
        System.out.println("Name: " + name);
        System.out.println("Borrowed Books: " + borrowedBooks.size());
    }
}
