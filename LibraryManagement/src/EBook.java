public class EBook extends LibraryItem {

    String downloadLink;

    public EBook(int id, String title, String author, String category, String downloadLink) {
        super(id, title, author, category, 999); // 999 = unlimited
        this.downloadLink = downloadLink;
    }

    @Override
    public String getItemType() {
        return "EBook";
    }

    @Override
    public boolean isAvailable() {
        return true;
    }

    @Override
    public void issueCopy() {
    }


    @Override
    public void returnCopy() {
        }

    @Override
    public String toString() {
        return "[EBook] ID: " + id + " | Title: " + title +
                " | Author: " + author + " | Category: " + category +
                " | Link: " + downloadLink;
    }
}
