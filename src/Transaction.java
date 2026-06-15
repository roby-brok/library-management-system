import java.util.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

class Transaction {
    User user;
    Book book;
    LocalDate borrowDate;
    LocalDate returnDate;

    public Transaction(User user, Book book) {
        this.user = user;
        this.book = book;
        this.borrowDate = LocalDate.now();
    }

    public void returnBook() {
        this.returnDate = LocalDate.now();
    }

    public long calculateFine() {
        long daysLate = ChronoUnit.DAYS.between(borrowDate.plusDays(14), returnDate);
        return daysLate > 0 ? daysLate * 2 : 0;
    }

    public String toString() {
        return user.getName() + " borrowed " + book.getTitle() + " on " + borrowDate +
                (returnDate != null ? ", returned on " + returnDate + ", fine: $" + calculateFine() : "");
    }
}