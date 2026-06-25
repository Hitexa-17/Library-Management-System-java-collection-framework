public abstract class LibraryItem {

    int id;
    String title;
    String author;
    String category;
    int totalCopies;
    int availableCopies;

    public LibraryItem(int id, String title, String author, String category, int totalCopies) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.category = category;
        this.totalCopies = totalCopies;
        this.availableCopies = totalCopies;
    }

    public abstract String getItemType();

    public boolean isAvailable() {
        return availableCopies > 0;
    }

    public void issueCopy() {
        availableCopies--;
    }

    public void returnCopy() {
        if (availableCopies < totalCopies) {
            availableCopies++;
        }
    }

    @Override
    public String toString() {
        return "[" + getItemType() + "] ID: " + id + " | Title: " + title +
                " | Author: " + author + " | Category: " + category +
                " | Available: " + availableCopies + "/" + totalCopies;
    }
}