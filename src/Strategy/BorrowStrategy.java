package Strategy;

import java.time.LocalDate;

public interface BorrowStrategy {
    LocalDate calculateDueDate(LocalDate issueDate);
}

