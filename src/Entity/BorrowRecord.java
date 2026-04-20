package Entity;

import Enums.BookStatus;
import Enums.BorrowStatus;

import java.time.LocalDate;
import java.time.LocalTime;

public class BorrowRecord {
    private BookCopy bookCopy;
    private Patron patron;
    private Librarian librarian;
    private LocalDate issueddate;
    private LocalDate duedate;
    private LocalDate returneddate;
    private BorrowStatus borrowedStatus;
    private int borrowID;

    public int getBorrowID() {
        return borrowID;
    }

    public BorrowRecord(BookCopy bookCopy, Patron patron, Librarian librarian, LocalDate issueddate, LocalDate duedate, LocalDate returneddate, BorrowStatus borrowedStatus, int borrowID) {
        this.bookCopy = bookCopy;
        this.patron = patron;
        this.librarian = librarian;
        this.issueddate = issueddate;
        this.duedate = duedate;
        this.returneddate = returneddate;
        this.borrowedStatus = borrowedStatus;
        this.borrowID = borrowID;
    }
    public void markAsReturned(){
        this.returneddate = LocalDate.now();
        this.borrowedStatus = BorrowStatus.Returned;
        bookCopy.markAvailable();
    }
    public boolean overDue(){
        return (returneddate == null && LocalDate.now().isAfter(duedate));
    }

    public Patron getPatron() {
        return patron;
    }

    public void updateBorrowStatus(){
        if(borrowedStatus==BorrowStatus.Returned){
            return;
        }
        if(overDue()){
            borrowedStatus = BorrowStatus.Overdue;
        }
        else {
            borrowedStatus = BorrowStatus.Issued;
        }
    }

    public BookCopy getBookCopy() {
        return bookCopy;
    }

    public BorrowStatus getBorrowedStatus() {
        return borrowedStatus;
    }
}
