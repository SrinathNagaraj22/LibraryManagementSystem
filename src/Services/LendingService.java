package Services;

import Entity.Book;
import Entity.BookCopy;
import Entity.BorrowRecord;
import Entity.Patron;
import Enums.BookStatus;
import Enums.BorrowStatus;
import Factory.BorrowRecordFactory;
import Strategy.BorrowStrategy;
import Strategy.NormalStrategy;
import Strategy.PremiumStrategy;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class LendingService {

    private List<BorrowRecord> borrowRecordList;
    private BookService bookService;
    private PatronService patronService;

    public LendingService(BookService bookService) {
        this.bookService = bookService;
        this.borrowRecordList = new ArrayList<>();
    }
    private BorrowStrategy getStrategy(Patron patron) {
        if (patron.getSubscription().equals("Premium")) {
            return new PremiumStrategy();
        }
        return new NormalStrategy();
    }

    public BorrowRecord checkoutBook(String isbn, Patron patron) {
        Book book = bookService.searchBookByISBN(isbn);
        if (book == null) {
            System.out.println("Book not found");
            return null;
        }
        for (BookCopy copy : book.getBookCopyList()) {
            if (copy.getBookstatus() == BookStatus.Available) {
                copy.markIssued();
                LocalDate issueDate = LocalDate.now();
                BorrowStrategy strategy = getStrategy(patron);
                LocalDate dueDate = strategy.calculateDueDate(issueDate);
                BorrowRecord record = BorrowRecordFactory.createBorrowRecord(
                        copy,
                        patron,
                        issueDate,
                        dueDate,
                        generateId()
                );
                borrowRecordList.add(record);
                return record;
            }
        }
        System.out.println("No available copy");
        return null;
    }

    private int generateId() {
        return borrowRecordList.size() + 1;
    }
    public BorrowRecord returnBook(int recordId) {
        for (BorrowRecord record : borrowRecordList) {
            if (record.getBorrowID() == recordId) {
                if (record.getBorrowedStatus() == BorrowStatus.Returned) {
                    System.out.println("Book already returned");
                    return record;
                }
                record.markAsReturned();
                return record;
            }
        }
        System.out.println("Record not found");
        return null;
    }
    public List<BorrowRecord> getBorrowHistoryByPatronId(int patronId) {
        List<BorrowRecord> borrowRecords = new ArrayList<>();
        for (BorrowRecord record : borrowRecordList) {
            if (record.getPatron().getId() == patronId) {
                borrowRecords.add(record);
            }
        }
        return borrowRecords;
    }

}