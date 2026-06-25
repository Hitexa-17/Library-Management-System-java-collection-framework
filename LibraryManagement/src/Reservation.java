
public class Reservation {

    Member member;
    int bookId;
    String reservedAt;

    public Reservation(Member member, int bookId) {
        this.member = member;
        this.bookId = bookId;

        this.reservedAt = new java.util.Date().toString();
    }

    @Override
    public String toString() {
        return member.name + " (ID: " + member.id + ") reserved book #" +
               bookId + " at " + reservedAt;
    }
}
