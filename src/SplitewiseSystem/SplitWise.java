package SplitewiseSystem;

import SplitewiseSystem.Entity.Expenses;
import SplitewiseSystem.Entity.Group;
import SplitewiseSystem.Entity.Users;
import java.util.*;

public class SplitWise {
    public static void main(String[]ags){
        Users users1=new Users("U1","Anwesha");
        Users users2=new Users("U2","Mooni");
        Users users3=new Users("U3","Meera");

        Group group=new Group("G1");
        group.addMembers(users1);
        group.addMembers(users2);
        group.addMembers(users3);

        List<Users> users=Arrays.asList(users1,users2,users3);
        group.addExpenses(new Expenses(users1,300.00,users));
        group.addExpenses(new Expenses(users3,150.0,users));
        group.showBalances();
    }
}
