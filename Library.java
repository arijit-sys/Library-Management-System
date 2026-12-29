
import java.util.ArrayList;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.io.File;
import java.io.BufferedReader;
import java.io.FileReader;

public class Library {

    private ArrayList<Book> books;
    private ArrayList<Member> members;
    private ArrayList<Loan> loans;

    private void saveBooks() {
    try {
        BufferedWriter writer =
            new BufferedWriter(new FileWriter("books.txt"));

        for (Book book : books) {
            writer.write(
                book.getBookId() + "|" +
                book.getTitle() + "|" +
                book.getAuthor() + "|" +
                book.isAvailable()
            );

            writer.newLine();
        }

        writer.close();
        System.out.println("Books saved successfully!");

    } catch (IOException e) {
        System.out.println("Error saving books!");
    }
}

    // Constructor
    public Library() {
    books = new ArrayList<>();
    members = new ArrayList<>();
    loans = new ArrayList<>();

    loadBooks();
    loadMembers();
    loadLoans();

    System.out.println("Books loaded: " + books.size());
    System.out.println("Members loaded: " + members.size());
    System.out.println("Loans loaded: " + loans.size());
}
    // Add a book
    
    public void addBook(Book book) {
    if (findBook(book.getBookId()) != null) {
        System.out.println("Book ID already exists!");
        return;
    }

    books.add(book);
    saveBooks();

    System.out.println("Book added successfully!");
}


    // Register a member
    
    public void addMember(Member member) {
    if (findMember(member.getMemberId()) != null) {
        System.out.println("Member ID already exists!");
        return;
    }

    members.add(member);
    saveMembers();

    System.out.println("Member registered successfully!");
}


    // Find book using ID
    public Book findBook(int id) {
        for (Book book : books) {
            if (book.getBookId() == id) {
                return book;
            }
        }
        return null;
    }

    // Find member using ID
    public Member findMember(int id) {
        for (Member member : members) {
            if (member.getMemberId() == id) {
                return member;
            }
        }
        return null;
    }

    // Display all books
    public void displayBooks() {
        for (Book book : books) {
            book.displayBook();
            System.out.println("----------------");
        }
    }

    // Issue a book
    public void issueBook(int bookId, int memberId) {

        Book book = findBook(bookId);
        Member member = findMember(memberId);

        if (book == null || member == null) {
            System.out.println("Invalid book or member ID.");
            return;
        }

        if (!book.isAvailable()) {
            System.out.println("Book is already issued.");
            return;
        }

        if (member.getBorrowedBooks().size() >= 3) {
            System.out.println("Maximum limit of 3 books reached.");
            return;
        }

        book.issueBook();
        saveBooks();
        member.borrowBook(book);

        Loan loan = new Loan(book, member);
        loans.add(loan);
        saveLoans();

        System.out.println("Book issued successfully!");
    }
    //Save members
    private void saveMembers() {
    try {
        BufferedWriter writer =
            new BufferedWriter(new FileWriter("members.txt"));

        for (Member member : members) {
            writer.write(
                member.getMemberId() + "|" +
                member.getName()
            );

            writer.newLine();
        }

        writer.close();
        System.out.println("Members saved successfully!");

    } catch (IOException e) {
        System.out.println("Error saving members!");
    }
}
// Load Members
private void loadMembers() {
    File file = new File("members.txt");

    if (!file.exists()) {
        return;
    }

    try {
        BufferedReader reader =
            new BufferedReader(new FileReader(file));

        String line;

        while ((line = reader.readLine()) != null) {

            String[] data = line.split("\\|");

            int id = Integer.parseInt(data[0]);
            String name = data[1];

            Member member = new Member(id, name);

            members.add(member);
        }

        reader.close();

    } catch (IOException e) {
        System.out.println("Error loading members!");
    }
}

    // Return a book
    public void returnBook(int bookId, int memberId) {

        Book book = findBook(bookId);
        Member member = findMember(memberId);

        if (book == null || member == null) {
            System.out.println("Invalid book or member ID.");
            return;
        }

        if (!member.getBorrowedBooks().contains(book)) {
            System.out.println("This member has not borrowed this book.");
            return;
        }

        book.returnBook();
        saveBooks();
        member.returnBook(book);

        // Update loan record
        for (Loan loan : loans) {
            if (loan.getBook() == book &&
                loan.getMember() == member &&
                !loan.isReturned()) {

                loan.completeLoan();
                saveLoans();
                break;
            }
        }

        System.out.println("Book returned successfully!");
    }

    //Load Books
    private void loadBooks() {
    File file = new File("books.txt");

    if (!file.exists()) {
        return;
    }

    try {
        BufferedReader reader =
            new BufferedReader(new FileReader(file));

        String line;

        while ((line = reader.readLine()) != null) {

            String[] data = line.split("\\|");

            int id = Integer.parseInt(data[0]);
            String title = data[1];
            String author = data[2];
            boolean available = Boolean.parseBoolean(data[3]);

            Book book = new Book(id, title, author);

            if (!available) {
                book.issueBook();
            }

            books.add(book);
        }

        reader.close();

    } catch (IOException e) {
        System.out.println("Error loading books!");
    }
}

    // Display all members
    public void displayMembers() {
        for (Member member : members) {
            member.displayMember();
            System.out.println("----------------");
        }
    }

    // Save Loan
    private void saveLoans() {
    try {
        BufferedWriter writer =
            new BufferedWriter(new FileWriter("loans.txt"));

        for (Loan loan : loans) {

            String returnDate = "";

            if (loan.getReturnDate() != null) {
                returnDate = loan.getReturnDate().toString();
            }

            writer.write(
                loan.getBook().getBookId() + "|" +
                loan.getMember().getMemberId() + "|" +
                loan.getIssueDate() + "|" +
                returnDate
            );

            writer.newLine();
        }

        writer.close();
        System.out.println("Loan records saved successfully!");

    } catch (IOException e) {
        System.out.println("Error saving loan records!");
    }
}

// Load Loans
private void loadLoans() {
    File file = new File("loans.txt");

    if (!file.exists()) {
        return;
    }

    try {
        BufferedReader reader =
            new BufferedReader(new FileReader(file));

        String line;

        while ((line = reader.readLine()) != null) {

            String[] data = line.split("\\|", -1);

            int bookId = Integer.parseInt(data[0]);
            int memberId = Integer.parseInt(data[1]);

            LocalDate issueDate = LocalDate.parse(data[2]);

            LocalDate returnDate = null;

            if (!data[3].isEmpty()) {
                returnDate = LocalDate.parse(data[3]);
            }

            Book book = findBook(bookId);
            Member member = findMember(memberId);

            if (book != null && member != null) {

                Loan loan = new Loan(
                    book, member, issueDate, returnDate
                );

                loans.add(loan);

                if (!loan.isReturned()) {
                    book.issueBook();
                    member.borrowBook(book);
                }
            }
        }

        reader.close();

    } catch (IOException | NumberFormatException e) {
        System.out.println("Error loading loan records!");
    }
}

    // Display loan records
    public void displayLoans() {
        for (Loan loan : loans) {
            loan.displayLoan();
            System.out.println("----------------");
        }
    }
}
