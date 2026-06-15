import java.util.*;
import java.time.*;

abstract class User {
    protected String userId;
    protected String name;
    protected int maxBooks;

    public User(String userId, String name, int maxBooks) {
        this.userId = userId;
        this.name = name;
        this.maxBooks = maxBooks;
    }

    public String getUserId() { return userId; }
    public String getName() { return name; }
    public int getMaxBooks() { return maxBooks; }

    public abstract String getUserType();
}

// Student class - Inheritance
class Student extends User {
    public Student(String userId, String name) {
        super(userId, name, 3);
    }

    @Override
    public String getUserType() {
        return "Student";
    }
}