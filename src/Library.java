import java.util.*;
import java.time.*;

class Library {
    private List<Book> books = new ArrayList<>();
    private List<User> users = new ArrayList<>();
    private List<Transaction> transactions = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
    }

    public void addUser(User user) {
        users.add(user);
    }

    public Book searchBook(String id) {
        for (Book b : books) {
            if (b.getId().equalsIgnoreCase(id)) return b;
        }
        return null;
    }

    public User findUser(String id) {
        for (User u : users) {
            if (u.getUserId().equalsIgnoreCase(id)) return u;
        }
        return null;
    }

    public void borrowBook(String userId, String bookId) {
        User user = findUser(userId);
        Book book = searchBook(bookId);
        if (user == null || book == null || !book.isAvailable()) {
            System.out.println("Borrowing failed. Not in stock at the moment.");
            return;
        }
        book.borrow();
        transactions.add(new Transaction(user, book));
        System.out.println(user.getName() + " borrowed " + book.getTitle());
    }

    public void returnBook(String bookId) {
        for (Transaction t : transactions) {
            if (t.book.getId().equalsIgnoreCase(bookId) && t.returnDate == null) {
                t.book.returnBook();
                t.returnBook();
                System.out.println(t);
                return;
            }
        }
        System.out.println("Book return failed.");
    }

    public void showBooks() {
        for (Book b : books) {
            System.out.println(b);
        }
    }
}
