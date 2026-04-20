package Factory;

import Entity.BookCopy;
import Entity.BorrowRecord;
import Entity.Patron;
import Enums.BorrowStatus;

import java.time.LocalDate;

public class BorrowRecordFactory {

    public static BorrowRecord createBorrowRecord(
            BookCopy copy,
            Patron patron,
            LocalDate issueDate,
            LocalDate dueDate,
            int id
    ) {
        return new BorrowRecord(
                copy,
                patron,
                null,
                issueDate,
                dueDate,
                null,
                BorrowStatus.Issued,
                id
        );
    }
}