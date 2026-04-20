import Entity.*;
import Enums.BookStatus;
import Services.*;

public class Main {
    public static void main(String[] args) {
        BookService bookService = new BookService();
        PatronService patronService = new PatronService();
        LendingService lendingService = new LendingService(bookService);

        Book book = new Book("War and Peace", "Leo Tolstoy", "ISBN001", "1867");
        bookService.addNewBook(book);

        BookCopy copy1 = new BookCopy(1, BookStatus.Available, book);
        BookCopy copy2 = new BookCopy(2, BookStatus.Available, book);

        bookService.addBookCopy(copy1);
        bookService.addBookCopy(copy2);

        Patron patron = new Patron(1, "Srinath", "TN", "1234567890", "Premium");
        patronService.registerPatron(patron);

        System.out.println("---- Checkout ----");
        BorrowRecord record = lendingService.checkoutBook("ISBN001", patron);

        if (record != null) {
            System.out.println("Book issued successfully. Record ID: " + record.getBorrowID());
        }

        System.out.println("\n---- Borrow History ----");
        for (BorrowRecord r : lendingService.getBorrowHistoryByPatronId(1)) {
            System.out.println("Record ID: " + r.getBorrowID() +
                    " | Status: " + r.getBorrowedStatus());
        }

        System.out.println("\n---- Return Book ----");
        if (record != null) {
            lendingService.returnBook(record.getBorrowID());
            System.out.println("Book returned successfully.");
        }

        System.out.println("\n---- Updated Borrow History ----");
        for (BorrowRecord r : lendingService.getBorrowHistoryByPatronId(1)) {
            System.out.println("Record ID: " + r.getBorrowID() +
                    " | Status: " + r.getBorrowedStatus());
        }
    }
}