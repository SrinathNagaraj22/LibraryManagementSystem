package Strategy;

import java.time.LocalDate;

public class NormalStrategy implements BorrowStrategy{


    @Override
    public LocalDate calculateDueDate(LocalDate issueDate) {
        return issueDate.plusDays(14);
    }
}
