import java.util.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class LMS {
    public static void main(String[] args) {
        Library lib = new Library();
        Scanner scanner = new Scanner(System.in);

        lib.addBook(new Book("B001", "1984", "George Orwell"));
        lib.addBook(new Book("B002", "The Hobbit", "J.R.R. Tolkien"));

        lib.addUser(new Student("U001", "Alice"));
        lib.addUser(new Staff("U002", "Smith"));
        lib.addUser(new Student("U003", "Roberto"));
        lib.addUser(new Staff("U004", "Vasile"));
        lib.addUser(new Student("U005", "Adrian"));
        lib.addUser(new Staff("U006", "Alin"));

        while (true) {
            System.out.println("\nLibrary Menu:");
            System.out.println("1. Show Books");
            System.out.println("2. Borrow Book");
            System.out.println("3. Return Book");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    lib.showBooks();
                    break;
                case 2:
                    System.out.print("Enter User ID: ");
                    String userId = scanner.nextLine();
                    System.out.print("Enter Book ID: ");
                    String bookId = scanner.nextLine();
                    lib.borrowBook(userId, bookId);
                    break;
                case 3:
                    System.out.print("Enter Book ID to return: ");
                    String returnBookId = scanner.nextLine();
                    lib.returnBook(returnBookId);
                    break;
                case 4:
                    System.out.println("Exiting Library System.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
