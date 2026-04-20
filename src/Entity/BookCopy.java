package Entity;

import Enums.BookStatus;

public class BookCopy {
    private int copyID;
    private BookStatus bookstatus;
    private Book book;

    public Book getBook() {
        return book;
    }

    public BookCopy(int copyID, BookStatus bookstatus, Book book) {
        this.copyID = copyID;
        this.bookstatus = bookstatus;
        this.book = book;
    }

    public int getCopyID() {
        return copyID;
    }

    public void setCopyID(int copyID) {
        this.copyID = copyID;
    }

    public BookStatus getBookstatus() {
        return bookstatus;
    }

    public void markAvailable(){
        this.bookstatus = BookStatus.Available;
    }
    public void markIssued(){
        this.bookstatus = BookStatus.Issued;
    }
}
