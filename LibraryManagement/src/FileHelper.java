import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class FileHelper {

    String filePath;

    public FileHelper(String filePath) {
        this.filePath = filePath;
    }


    public void saveBooks(ArrayList<LibraryItem> books) {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(filePath));
            for (LibraryItem b : books) {
                if (b instanceof Book) {
                    Book physicalBook = (Book) b;

                    writer.write(b.id + "," + b.title + "," + b.author + "," +
                                 b.category + "," + b.totalCopies);
                    writer.newLine(); // go to next line
                }
            }
            writer.close();
        } catch (IOException e) {
            System.out.println("Warning: Could not save data. " + e.getMessage());
        }
    }


    public ArrayList<Book> loadBooks() {
        ArrayList<Book> books = new ArrayList<>();
        File file = new File(filePath);


        if (!file.exists()) {
            return books;
        }

        try {
            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] parts = line.split(",");
                int id = Integer.parseInt(parts[0]);
                String title = parts[1];
                String author = parts[2];
                String category = parts[3];
                int totalCopies = Integer.parseInt(parts[4]);
                books.add(new Book(id, title, author, category, totalCopies));
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("Warning: Could not load saved data. " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Warning: Saved data file seems corrupted. Starting fresh.");
        }

        return books;
    }
}
