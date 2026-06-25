import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static LibraryData data = new LibraryData();
    static FileHelper fileHelper = new FileHelper("books.txt");

    public static void main(String[] args) {

        ArrayList<Book> savedBooks = fileHelper.loadBooks();
        for (Book b : savedBooks) {
            data.addBook(b);
        }

        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt("Enter Choice: ");

            if (choice == 1) {
                addItem();
            } else if (choice == 2) {
                displayAllItems();
            } else if (choice == 3) {
                searchItem();
            } else if (choice == 4) {
                removeItem();
            } else if (choice == 5) {
                registerMember();
            } else if (choice == 6) {
                displayAllMembers();
            } else if (choice == 7) {
                issueItem();
            } else if (choice == 8) {
                returnItem();
            } else if (choice == 9) {
                reserveItem();
            } else if (choice == 10) {
                showNextReservation();
            } else if (choice == 11) {
                issueReservedItem();
            } else if (choice == 12) {
                sortByTitle();
            } else if (choice == 13) {
                sortByAuthor();
            } else if (choice == 0) {
                fileHelper.saveBooks(data.bookList);
                System.out.println("Data saved. Goodbye!");
                running = false;
            } else {
                System.out.println("Invalid choice. Please try again.");
            }
        }

        sc.close();
    }

    static void printMenu() {
        System.out.println("\n LIBRARY MANAGEMENT SYSTEM ");
        System.out.println("1.  Add Item (Book / EBook)");
        System.out.println("2.  Display All Items");
        System.out.println("3.  Search Item by ID");
        System.out.println("4.  Remove Item");
        System.out.println("5.  Register Member (Student / Faculty)");
        System.out.println("6.  Display Members");
        System.out.println("7.  Issue Item to Member");
        System.out.println("8.  Return Item");
        System.out.println("9.  Reserve Item for Member");
        System.out.println("10. Show Next Reservation");
        System.out.println("11. Issue Reserved Item");
        System.out.println("12. Sort Items by Title");
        System.out.println("13. Sort Items by Author");
        System.out.println("0.  Save & Exit");
    }

    static void addItem() {
        int type = readInt("1. Physical Book   2. EBook\nChoose type: ");
        int id = readInt("Enter ID: ");

        if (data.findBook(id) != null) {
            System.out.println("Error: An item with ID " + id + " already exists.");
            return;
        }

        String title = readString("Enter Title: ");
        String author = readString("Enter Author: ");
        String category = readCategory();

        LibraryItem item;

        if (type == 2) {
            String link = readString("Enter Download Link: ");
            item = new EBook(id, title, author, category, link);
        } else {
            int copies = readInt("Enter Total Copies: ");
            if (copies < 1) {
                System.out.println("Error: Copies must be at least 1.");
                return;
            }
            item = new Book(id, title, author, category, copies);
        }

        data.addBook(item);
        System.out.println("Item added: " + item);
    }

    static void displayAllItems() {
        if (data.bookList.isEmpty()) {
            System.out.println("No items in the library yet.");
            return;
        }
        System.out.println("--- All Library Items ---");
        for (LibraryItem item : data.bookList) {
            System.out.println(item);
        }
    }

    static void searchItem() {
        int id = readInt("Enter Item ID: ");
        LibraryItem item = data.findBook(id);
        if (item == null) {
            System.out.println("No item found with ID: " + id);
        } else {
            System.out.println("Found: " + item);
        }
    }

    static void removeItem() {
        int id = readInt("Enter Item ID to remove: ");
        boolean removed = data.removeBook(id);
        if (removed) {
            System.out.println("Item removed successfully.");
        } else {
            System.out.println("No item found with ID: " + id);
        }
    }

    static void registerMember() {
        int type = readInt("1. Student   2. Faculty\nChoose member type: ");
        int id = readInt("Enter Member ID: ");

        if (data.findMember(id) != null) {
            System.out.println("Error: A member with ID " + id + " is already registered.");
            return;
        }

        String name = readString("Enter Name: ");
        String memberType = (type == 2) ? "Faculty" : "Student";

        Member member = new Member(id, name, memberType);
        data.addMember(member);
        System.out.println("Registered: " + member);
    }

    static void displayAllMembers() {
        if (data.memberList.isEmpty()) {
            System.out.println("No members registered yet.");
            return;
        }
        System.out.println("--- All Members ---");
        for (Member m : data.memberList) {
            System.out.println(m);
        }
    }

    static void issueItem() {
        int itemId = readInt("Enter Item ID: ");
        int memberId = readInt("Enter Member ID: ");

        LibraryItem item = data.findBook(itemId);
        if (item == null) {
            System.out.println("Error: No item found with ID: " + itemId);
            return;
        }

        Member member = data.findMember(memberId);
        if (member == null) {
            System.out.println("Error: No member found with ID: " + memberId);
            return;
        }

        if (!item.isAvailable()) {
            System.out.println("Error: Item #" + itemId + " has no copies available.");
            return;
        }

        if (!member.canBorrow()) {
            System.out.println("Error: " + member.name + " has reached the borrow limit of "
                    + member.getMaxAllowed() + ".");
            return;
        }

        item.issueCopy();
        member.incrementBorrowedCount();
        System.out.println("Item issued to " + member.name + " successfully.");
    }

    static void returnItem() {
        int itemId = readInt("Enter Item ID: ");
        int memberId = readInt("Enter Member ID: ");

        LibraryItem item = data.findBook(itemId);
        if (item == null) {
            System.out.println("Error: No item found with ID: " + itemId);
            return;
        }

        Member member = data.findMember(memberId);
        if (member == null) {
            System.out.println("Error: No member found with ID: " + memberId);
            return;
        }

        item.returnCopy();
        member.decrementBorrowedCount();
        System.out.println("Item returned by " + member.name + " successfully.");
    }

    static void reserveItem() {
        int itemId = readInt("Enter Item ID: ");
        int memberId = readInt("Enter Member ID: ");

        LibraryItem item = data.findBook(itemId);
        if (item == null) {
            System.out.println("Error: No item found with ID: " + itemId);
            return;
        }

        Member member = data.findMember(memberId);
        if (member == null) {
            System.out.println("Error: No member found with ID: " + memberId);
            return;
        }

        data.addReservation(itemId, member);
        System.out.println("Reservation added for " + member.name + ".");
    }

    static void showNextReservation() {
        int itemId = readInt("Enter Item ID: ");
        Reservation next = data.peekReservation(itemId);
        if (next == null) {
            System.out.println("No reservations for item #" + itemId + ".");
        } else {
            System.out.println("Next in line: " + next);
        }
    }

    static void issueReservedItem() {
        int itemId = readInt("Enter Item ID: ");

        Reservation next = data.peekReservation(itemId);
        if (next == null) {
            System.out.println("No reservations to fulfill for item #" + itemId + ".");
            return;
        }

        LibraryItem item = data.findBook(itemId);
        if (item == null) {
            System.out.println("Error: No item found with ID: " + itemId);
            return;
        }

        Member member = next.member;

        if (!item.isAvailable()) {
            System.out.println("Error: Item #" + itemId + " is still not available.");
            return;
        }

        if (!member.canBorrow()) {
            System.out.println("Error: " + member.name + " has reached their borrow limit.");
            return;
        }

        data.pollReservation(itemId);
        item.issueCopy();
        member.incrementBorrowedCount();
        System.out.println("Reserved item issued to " + member.name + ".");
    }

    static void sortByTitle() {
        if (data.bookList.isEmpty()) {
            System.out.println("No items to sort.");
            return;
        }
        ArrayList<LibraryItem> sorted = new ArrayList<LibraryItem>(data.bookList);
        Collections.sort(sorted, new Comparator<LibraryItem>() {
            public int compare(LibraryItem a, LibraryItem b) {
                return a.title.compareToIgnoreCase(b.title);
            }
        });
        System.out.println("--- Sorted by Title ---");
        for (LibraryItem item : sorted) {
            System.out.println(item);
        }
    }

    static void sortByAuthor() {
        if (data.bookList.isEmpty()) {
            System.out.println("No items to sort.");
            return;
        }
        ArrayList<LibraryItem> sorted = new ArrayList<LibraryItem>(data.bookList);
        Collections.sort(sorted, new Comparator<LibraryItem>() {
            public int compare(LibraryItem a, LibraryItem b) {
                return a.author.compareToIgnoreCase(b.author);
            }
        });
        System.out.println("--- Sorted by Author ---");
        for (LibraryItem item : sorted) {
            System.out.println(item);
        }
    }

    static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine();
            try {
                return Integer.parseInt(line.trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    static String readString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("This field cannot be empty.");
        }
    }

    static String readCategory() {
        String[] categories = {"FICTION", "NON_FICTION", "SCIENCE", "TECHNOLOGY",
                "HISTORY", "BIOGRAPHY", "OTHER"};
        System.out.println("Categories: FICTION, NON_FICTION, SCIENCE, TECHNOLOGY, HISTORY, BIOGRAPHY, OTHER");
        while (true) {
            System.out.print("Enter Category: ");
            String input = sc.nextLine().trim().toUpperCase().replace(' ', '_');
            for (String cat : categories) {
                if (cat.equals(input)) {
                    return input;
                }
            }
            System.out.println("Not a valid category. Please choose from the list above.");
        }
    }
}