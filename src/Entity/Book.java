package Entity;

import java.util.ArrayList;
import java.util.List;

public class Book {
    private String bookTitle;
    private String author;
    private String ISBN;
    private String publicationYear;
    List<BookCopy> bookCopyList;

    public Book(String bookTitle, String author, String ISBN, String publicationYear) {
        this.bookTitle = bookTitle;
        this.author = author;
        this.ISBN = ISBN;
        this.publicationYear = publicationYear;
        bookCopyList = new ArrayList<>();
    }

    public List<BookCopy> getBookCopyList() {
        return bookCopyList;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public void setBookTitle(String bookTitle) {
        this.bookTitle = bookTitle;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getISBN() {
        return ISBN;
    }

    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    public String getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(String publicationYear) {
        this.publicationYear = publicationYear;
    }
}
