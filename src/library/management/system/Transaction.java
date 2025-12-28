
package library.management.system;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Objects;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Transaction {

    private final String bookIsbn;
    private final String memberId;
    private final LocalDate dateBorrowed;
    private final LocalDate dueDate;
    private LocalDate dateReturned;

    public Transaction(String bookIsbn, String memberId, LocalDate dateBorrowed, LocalDate dueDate) {
        this.bookIsbn = Objects.requireNonNull(bookIsbn, "ISBN فارغ");
        this.memberId = Objects.requireNonNull(memberId, "رقم العضو فارغ");
        this.dateBorrowed = Objects.requireNonNull(dateBorrowed, "تاريخ الاستعارة فارغ");
        this.dueDate = Objects.requireNonNull(dueDate, "تاريخ الاستحقاق فارغ");
    }

    public String getBookIsbn() {
        return bookIsbn;
    }

    public String getMemberId() {
        return memberId;
    }

    public LocalDate getDateBorrowed() {
        return dateBorrowed;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getDateReturned() {
        return dateReturned;
    }

    public boolean isActive() {
        return dateReturned == null;
    }

    public void markReturned(LocalDate returnDate) {
        if (this.dateReturned != null) {
            throw new IllegalStateException("تم إرجاع هذا الكتاب مسبقاً.");
        }
        this.dateReturned = Objects.requireNonNull(returnDate, "تاريخ الإرجاع فارغ");
    }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return "Transaction{"
                + "isbn='" + bookIsbn + '\''
                + ", memberId='" + memberId + '\''
                + ", borrowed=" + dateBorrowed.format(fmt)
                + ", due=" + dueDate.format(fmt)
                + ", returned=" + (dateReturned == null ? "—" : dateReturned.format(fmt))
                + '}';
    }
}

