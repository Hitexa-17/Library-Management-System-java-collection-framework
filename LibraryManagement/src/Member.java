
public class Member {

    int id;
    String name;
    String type;
    int borrowedCount;
    static final int STUDENT_LIMIT = 3;
    static final int FACULTY_LIMIT = 10;


    public Member(int id, String name, String type) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.borrowedCount = 0;
    }

    public int getMaxAllowed() {
        if (type.equals("Faculty")) {
            return FACULTY_LIMIT;
        }
        return STUDENT_LIMIT;
    }

    public boolean canBorrow() {
        return borrowedCount < getMaxAllowed();
    }

    public void incrementBorrowedCount() {
        borrowedCount++;
    }

    public void decrementBorrowedCount() {
        if (borrowedCount > 0) {
            borrowedCount--;
        }
    }

    @Override
    public String toString() {
        return "[" + type + "] ID: " + id + "  Name: " + name +
               " Borrowed: " + borrowedCount + "/" + getMaxAllowed();
    }
}
