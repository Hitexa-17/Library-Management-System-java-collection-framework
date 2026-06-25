import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

public class LibraryData {


    ArrayList<LibraryItem> bookList = new ArrayList<>();

    HashMap<Integer, LibraryItem> bookMap = new HashMap<>();

    ArrayList<Member> memberList = new ArrayList<>();

    HashMap<Integer, Member> memberMap = new HashMap<>();

    HashMap<Integer, Queue<Reservation>> reservationMap = new HashMap<>();


    public boolean addBook(LibraryItem book) {
        if (bookMap.containsKey(book.id)) {
            return false;
        }
        bookList.add(book);
        bookMap.put(book.id, book);
        return true;
    }


    public LibraryItem findBook(int id) {
        return bookMap.get(id);
    }


    public boolean removeBook(int id) {
        LibraryItem book = bookMap.get(id);
        if (book == null) {
            return false;
        }
        bookMap.remove(id);
        bookList.remove(book);
        return true;
    }


    public boolean addMember(Member member) {
        if (memberMap.containsKey(member.id)) {
            return false;
        }
        memberList.add(member);
        memberMap.put(member.id, member);
        return true;
    }


    public Member findMember(int id) {
        return memberMap.get(id);
    }

    public void addReservation(int bookId, Member member) {
        if (!reservationMap.containsKey(bookId)) {
            reservationMap.put(bookId, new LinkedList<>());
        }
        reservationMap.get(bookId).add(new Reservation(member, bookId));
    }


    public Reservation peekReservation(int bookId) {
        Queue<Reservation> queue = reservationMap.get(bookId);
        if (queue == null || queue.isEmpty()) {
            return null;
        }
        return queue.peek();
    }


    public Reservation pollReservation(int bookId) {
        Queue<Reservation> queue = reservationMap.get(bookId);
        if (queue == null || queue.isEmpty()) {
            return null;
        }
        return queue.poll();
    }
}
