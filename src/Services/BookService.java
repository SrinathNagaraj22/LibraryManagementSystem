package Services;

import Entity.Book;
import Entity.BookCopy;
import Enums.BookStatus;

import java.util.ArrayList;
import java.util.List;

public class BookService {

    private List<Book> booklist;

    public BookService() {
        booklist = new ArrayList<>();
    }

    public void addNewBook(Book book) {
        for (Book existingBook : booklist) {
            if (existingBook.getISBN().equals(book.getISBN())) {
                System.out.println("Book is already available with this ISBN code");
                return;
            }
        }
        booklist.add(book);
    }

    public void addBookCopy(BookCopy bookCopy) {
        Book existingBook = searchBookByISBN(bookCopy.getBook().getISBN());

        if (existingBook == null) {
            System.out.println("Book not found");
            return;
        }

        existingBook.getBookCopyList().add(bookCopy);
    }

    public void removeBookCopy(BookCopy bookCopy) {
        Book existingBook = searchBookByISBN(bookCopy.getBook().getISBN());

        if (existingBook == null) {
            System.out.println("Book not found");
            return;
        }

        existingBook.getBookCopyList().remove(bookCopy);
    }

    public Book searchBookByISBN(String ISBN) {
        for (Book existingBook : booklist) {
            if (existingBook.getISBN().equals(ISBN)) {
                return existingBook;
            }
        }
        return null;
    }
}