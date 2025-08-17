// Custom Exception
class BorrowLimitException extends Exception {
    public BorrowLimitException(String msg) {
        super(msg);
    }
}

// Abstract Class
abstract class LibraryMember {
    private String name;
    private int borrowedBooks;

    public LibraryMember(String name, int borrowedBooks) throws BorrowLimitException {
        if (name == null || name.trim().isEmpty())
            throw new BorrowLimitException("Name cannot be empty!");
        if (borrowedBooks < 0)
            throw new BorrowLimitException("Borrowed books cannot be negative!");
        this.name = name;
        this.borrowedBooks = borrowedBooks;
    }

    public String getName() { return name; }
    public int getBorrowedBooks() { return borrowedBooks; }
    protected void setBorrowedBooks(int count) { this.borrowedBooks = count; }

    public abstract void borrowBook(int count) throws BorrowLimitException;
}

// Student Class
class Student extends LibraryMember {
    private final int MAX_BORROW = 5;

    public Student(String name, int borrowedBooks) throws BorrowLimitException {
        super(name, borrowedBooks);
    }

    @Override
    public void borrowBook(int count) throws BorrowLimitException {
        if (getBorrowedBooks() + count > MAX_BORROW)
            throw new BorrowLimitException("Student cannot borrow more than " + MAX_BORROW + " books.");
        setBorrowedBooks(getBorrowedBooks() + count);
        System.out.println(getName() + " borrowed " + count + " book(s). Total now: " + getBorrowedBooks());
    }
}

// Teacher Class
class Teacher extends LibraryMember {
    private final int MAX_BORROW = 10;

    public Teacher(String name, int borrowedBooks) throws BorrowLimitException {
        super(name, borrowedBooks);
    }

    @Override
    public void borrowBook(int count) throws BorrowLimitException {
        if (getBorrowedBooks() + count > MAX_BORROW)
            throw new BorrowLimitException("Teacher cannot borrow more than " + MAX_BORROW + " books.");
        setBorrowedBooks(getBorrowedBooks() + count);
        System.out.println(getName() + " borrowed " + count + " book(s). Total now: " + getBorrowedBooks());
    }
}

// Guest Class
class Guest extends LibraryMember {
    private final int MAX_BORROW = 2;

    public Guest(String name, int borrowedBooks) throws BorrowLimitException {
        super(name, borrowedBooks);
    }

    @Override
    public void borrowBook(int count) throws BorrowLimitException {
        if (getBorrowedBooks() + count > MAX_BORROW)
            throw new BorrowLimitException("Guest cannot borrow more than " + MAX_BORROW + " books.");
        setBorrowedBooks(getBorrowedBooks() + count);
        System.out.println(getName() + " borrowed " + count + " book(s). Total now: " + getBorrowedBooks());
    }
}

// Main
public class LibraryMemberSystem {
    public static void main(String[] args) {
        try {
            LibraryMember s = new Student("Alice", 2);
            LibraryMember t = new Teacher("Mr. Bob", 8);
            LibraryMember g = new Guest("Charlie", 1);

            LibraryMember[] members = { s, t, g };

            // Polymorphism
            members[0].borrowBook(2); // valid
            members[1].borrowBook(2); // exceeds limit, triggers exception
            members[2].borrowBook(1); // valid

        } catch (BorrowLimitException e) {
            System.out.println("Borrow Error: " + e.getMessage());
        }
    }
}
