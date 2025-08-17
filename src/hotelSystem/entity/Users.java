package hotelSystem.entity;
import java.util.*;
public class Users {
    private Integer userId;
    private String name;
    private String email;

    public Users(Integer userId, String name, String email) {
        this.userId = userId;
        this.name = name;
        this.email = email;
    }

    public Integer getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
}
