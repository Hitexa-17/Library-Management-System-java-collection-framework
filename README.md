# Library Management System

A console-based Java application to manage books, ebooks, members, and borrowing records. Built using core Java — no frameworks, no databases, just clean OOP and the standard collections library.
 
---

## What This Project Does

You run it, a menu appears, and you can:

- Add physical books or digital ebooks to the catalogue
- Register students and faculty members
- Issue books to members and track who has what
- Return books and update availability automatically
- Reserve a book when all copies are taken — a queue holds the line
- Sort the entire catalogue by title or author
- Save everything to a file so data survives after the program closes
---

## How to Run

**Step 1 — Make sure Java is installed**
```
java --version
```
If nothing shows up, download JDK from https://adoptium.net

**Step 2 — Compile all files**
```
cd src
javac *.java
```

**Step 3 — Run**
```
java Main
```

That's it. The menu will appear.
 
---

## Project Structure

```
LibraryManagement/
│
├── src/
│   ├── Main.java          → Menu, user input, program entry point
│   ├── LibraryItem.java   → Abstract parent class for all items
│   ├── Book.java          → Physical book (extends LibraryItem)
│   ├── EBook.java         → Digital book (extends LibraryItem)
│   ├── Member.java        → Student or Faculty member
│   ├── Reservation.java   → One person waiting for one book
│   ├── LibraryData.java   → Stores all books, members, reservations
│   └── FileHelper.java    → Saves and loads books from books.txt
│
└── books.txt              → Auto-created on first save
```
 
---

## Menu Options

| Option | What it does |
|--------|-------------|
| 1 | Add a physical book or ebook |
| 2 | Display all items in the catalogue |
| 3 | Search for an item by ID |
| 4 | Remove an item |
| 5 | Register a student or faculty member |
| 6 | Display all registered members |
| 7 | Issue a book to a member |
| 8 | Return a book from a member |
| 9 | Reserve a book for a member |
| 10 | See who is next in line for a book |
| 11 | Issue the reserved book to the next person in queue |
| 12 | Sort all items by title |
| 13 | Sort all items by author |
| 0 | Save data and exit |
 
---

## Borrow Limits

| Member Type | Max Books at Once |
|-------------|-------------------|
| Student | 3 |
| Faculty | 10 |

The program checks this automatically. If a member is at their limit, the issue is blocked and a message is shown.
 
---

## How EBooks Work Differently

Physical books have a fixed number of copies. When all are borrowed, the book shows as unavailable.

EBooks have unlimited copies because a digital file can be shared with everyone at the same time. `isAvailable()` always returns true for an EBook, and `issueCopy()` does nothing — there is nothing to decrement.

This is handled through **method overriding** — `EBook` extends `LibraryItem` and overrides those three methods with its own behaviour.
 
---

## Java Concepts Used

**Inheritance** — `Book` and `EBook` both extend `LibraryItem`. Shared fields like `id`, `title`, `author` are written once in the parent.

**Abstract class** — `LibraryItem` has an abstract method `getItemType()`. Every child class must provide its own version.

**Method overriding** — `EBook` overrides `isAvailable()`, `issueCopy()`, and `returnCopy()` to behave differently from a physical book.

**ArrayList** — used to store books and members in insertion order, for display purposes.

**HashMap** — used to look up any book or member instantly by ID, without looping through the whole list.

**Queue (LinkedList)** — each book has its own waiting queue. First person to reserve is first to receive.

**Comparator** — used in `Collections.sort()` to sort items alphabetically by title or author.

**File I/O** — `BufferedWriter` saves books to `books.txt` on exit. `BufferedReader` loads them back on startup.

**Input validation** — `readInt()` and `readString()` loop until the user gives valid input. The program never crashes from a bad keystroke.
 
---

## Sample Run

```
===== LIBRARY MANAGEMENT SYSTEM =====
1.  Add Item (Book / EBook)
...
Enter Choice: 1
 
1. Physical Book   2. EBook
Choose type: 1
Enter ID: 101
Enter Title: The Alchemist
Enter Author: Paulo Coelho
Categories: FICTION, NON_FICTION, SCIENCE ...
Enter Category: FICTION
Enter Total Copies: 3
 
Item added: [Book] ID: 101 | Title: The Alchemist | Author: Paulo Coelho | Category: FICTION | Available: 3/3
```
 
---

## Known Limitations

- Data is saved for physical books only. EBooks and member data are re-entered each session (good extension idea).
- No login or authentication system.
- No due dates or fine calculation — straightforward borrow/return only.
---

## Possible Extensions

- Add due dates and calculate overdue fines
- Save member data and reservations to file as well
- Add a search by title or author name (not just ID)
- Build a simple GUI using Java Swing
---

*Built with Java SE — no external libraries or build tools required.*