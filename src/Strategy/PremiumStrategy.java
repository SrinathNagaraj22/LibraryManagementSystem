package Strategy;

import java.time.LocalDate;

public class PremiumStrategy implements BorrowStrategy{

    @Override
    public LocalDate calculateDueDate(LocalDate issueDate) {
        return issueDate.plusDays(30);
    }
}
