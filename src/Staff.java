import java.util.*;
import java.time.*;

class Staff extends User {
    public Staff(String userId, String name) {
        super(userId, name, 5);
    }

    @Override
    public String getUserType() {
        return "Staff";
    }
}
