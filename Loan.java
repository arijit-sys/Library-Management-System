
import java.time.LocalDate;

public class Loan {

    // Private data members
    private Book book;
    private Member member;
    private LocalDate issueDate;
    private LocalDate returnDate;

    // Constructor
    public Loan(Book book, Member member) {
        this.book = book;
        this.member = member;
        this.issueDate = LocalDate.now();
        this.returnDate = null;
    }
    public Loan(Book book, Member member,
            LocalDate issueDate, LocalDate returnDate) {

    this.book = book;
    this.member = member;
    this.issueDate = issueDate;
    this.returnDate = returnDate;
}

    // Getter methods
    public Book getBook() {
        return book;
    }

    public Member getMember() {
        return member;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    // Set return date
    public void completeLoan() {
        returnDate = LocalDate.now();
    }

    // Check whether book is returned
    public boolean isReturned() {
        return returnDate != null;
    }

    // Display loan details
    public void displayLoan() {
        System.out.println("Book: " + book.getTitle());
        System.out.println("Member: " + member.getName());
        System.out.println("Issue Date: " + issueDate);

        if (returnDate == null) {
            System.out.println("Return Date: Not Returned");
        } else {
            System.out.println("Return Date: " + returnDate);
        }
    }
}
