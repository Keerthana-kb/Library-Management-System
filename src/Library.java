import java.util.ArrayList;
import java.util.List;

public class Library {
    private final List<Book> books = new ArrayList<>();

    // Normalize input: trim, collapse spaces, lowercase
    private String norm(String s) {
        return s == null ? "" : s.trim().replaceAll("\\s+", " ").toLowerCase();
    }

    // 1) Add Book
    public void addBook(String title, String author) {
        books.add(new Book(title, author)); // Book constructor trims
        System.out.println("Book added successfully.");
    }

    // 2) View Books
    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }
        for (Book b : books) System.out.println(b);
    }

    // 3) Borrow Book (by title)
    public void borrowBook(String titleInput) {
        String t = norm(titleInput);

        // Prefer an available copy first
        for (Book b : books) {
            if (norm(b.getTitle()).equals(t) && b.isAvailable()) {
                b.borrowBook();
                return;
            }
        }
        // If matching title exists but none available, show message
        for (Book b : books) {
            if (norm(b.getTitle()).equals(t)) {
                b.borrowBook(); // will print "already borrowed"
                return;
            }
        }
        System.out.println("Book not found.");
    }

    // 4) Return Book (by title)
    public void returnBook(String titleInput) {
        String t = norm(titleInput);

        // Find a borrowed copy to return
        for (Book b : books) {
            if (norm(b.getTitle()).equals(t) && !b.isAvailable()) {
                b.returnBook();
                return;
            }
        }
        // If title exists but nothing is borrowed
        for (Book b : books) {
            if (norm(b.getTitle()).equals(t)) {
                b.returnBook(); // will print "not currently borrowed"
                return;
            }
        }
        System.out.println("Book not found.");
    }

    // 5) Search Book (by title or author, contains/substring, case-insensitive)
    public void searchBook(String keywordInput) {
        String kw = norm(keywordInput);
        boolean found = false;
        for (Book b : books) {
            if (norm(b.getTitle()).contains(kw) || norm(b.getAuthor()).contains(kw)) {
                System.out.println(b);
                found = true;
            }
        }
        if (!found) System.out.println("No matching books found.");
    }
}
