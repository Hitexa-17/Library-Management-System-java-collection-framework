public class Book extends LibraryItem {

    public Book(int id, String title, String author, String category, int totalCopies) {
        super(id, title, author, category, totalCopies);
    }

    @Override
    public String getItemType() {
        return "Book";
    }
}