
package library.management.system;

import java.time.LocalDate;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
public class Member {
    private final String memberId;
    private final String name;
    private final Set<String> borrowedIsbns = new HashSet<>();

  public Member(String memberId, String name) {
        if (memberId == null || memberId.isEmpty()) throw new IllegalArgumentException("رقم العضو فارغ");
        if (name == null || name.isEmpty()) throw new IllegalArgumentException("اسم العضو فارغ");
        this.memberId = memberId;
        this.name = name;
   }

    public String getMemberId() { return memberId; }
    public String getName() { return name; }
    public Set<String> getBorrowedIsbns() { return borrowedIsbns; }

    void addBorrowed(String isbn) { borrowedIsbns.add(isbn); }
    void removeBorrowed(String isbn) { borrowedIsbns.remove(isbn); }

    @Override
    public String toString() {
        return "Member{" +
                "memberId='" + memberId + '\'' +
                ", name='" + name + '\'' +
                ", borrowedCount=" + borrowedIsbns.size() +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Member)) return false;
        Member member = (Member) o;
        return memberId.equals(member.memberId);
    }

    @Override
    public int hashCode() { return Objects.hash(memberId); }
}
