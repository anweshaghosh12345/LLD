package SplitewiseSystem.Entity;
import java.util.*;

public class Expenses {
    private Users paidBy;
    private Double amount;
    private List<Users> involvedUsers;

    public Expenses(Users paidBy, Double amount, List<Users> involvedUsers) {
        this.paidBy = paidBy;
        this.amount = amount;
        this.involvedUsers = involvedUsers;
    }

    public Users getPaidBy() {
        return paidBy;
    }

    public Double getAmount() {
        return amount;
    }

    public List<Users> getInvolvedUsers() {
        return involvedUsers;
    }
}
