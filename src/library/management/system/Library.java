package library.management.system;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

public class Library {

    public static final int LOAN_DAYS = 14;//حددنا عدد ايام استعارة الكتاب 

    private final Map<String, Book> books = new HashMap<>();
    private final Map<String, Member> members = new HashMap<>();
    private final List<Transaction> transactions = new ArrayList<>();

    public void addBook(Book book) {
        if (books.containsKey(book.getIsbn())) {
            throw new IllegalArgumentException("يوجد كتاب بنفس ISBN بالفعل.");
        }
        books.put(book.getIsbn(), book);
    }

    public Collection<Book> getAllBooks() {
        return books.values();
    }

    public void registerMember(Member member) {
        if (members.containsKey(member.getMemberId())) {
            throw new IllegalArgumentException("يوجد عضو بنفس الرقم بالفعل.");
        }
        members.put(member.getMemberId(), member);
    }

    public Collection<Member> getAllMembers() {
        return members.values();
    }

    public Transaction borrowBook(String memberId, String isbn) {
        Member member = members.get(memberId);
        if (member == null) {
            throw new NoSuchElementException("العضو غير موجود.");
        }
        Book book = books.get(isbn);
        if (book == null) {
            throw new NoSuchElementException("الكتاب غير موجود.");
        }
        if (!book.isAvailable()) {
            throw new IllegalStateException("الكتاب ُمستعار حالياً.");
        }

        LocalDate now = LocalDate.now();
        LocalDate due = now.plusDays(LOAN_DAYS);
        Transaction tx = new Transaction(isbn, memberId, now, due);
        transactions.add(tx);

        book.setAvailable(false);
        member.addBorrowed(isbn);

        return tx;
    }

    public Transaction returnBook(String memberId, String isbn) {
        Member member = members.get(memberId);
        Book book = books.get(isbn);
        if (member == null || book == null) {
            throw new NoSuchElementException("العضو أو الكتاب غير موجود.");
        }
        Transaction activeTx = transactions.stream()
                .filter(t -> t.getBookIsbn().equals(isbn) && t.getMemberId().equals(memberId) && t.isActive())
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("لا توجد إعارة فعالة لهذا الكتاب."));

        activeTx.markReturned(LocalDate.now());
        book.setAvailable(true);
        member.removeBorrowed(isbn);

        return activeTx;
    }

    public List<Transaction> getAllTransactions() {
        return transactions;
    }
}
