import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== Library Management System ===");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. Search Book");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            // Safe numeric input
            while (!sc.hasNextInt()) {
                System.out.print("Invalid input. Enter a number (1-6): ");
                sc.next();
            }
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter book title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter author name: ");
                    String author = sc.nextLine();
                    library.addBook(title, author);
                }
                case 2 -> library.displayBooks();
                case 3 -> {
                    System.out.print("Enter book title to borrow: ");
                    String t = sc.nextLine();
                    library.borrowBook(t);
                }
                case 4 -> {
                    System.out.print("Enter book title to return: ");
                    String t = sc.nextLine();
                    library.returnBook(t);
                }
                case 5 -> {
                    System.out.print("Enter title/author keyword: ");
                    String kw = sc.nextLine();
                    library.searchBook(kw);
                }
                case 6 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 6);

        sc.close();
    }
}
