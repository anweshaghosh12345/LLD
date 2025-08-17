package SplitewiseSystem.Entity;

import java.util.*;

public class Group {
    private String groupId;
    private List<Users>members;
    private List<Expenses> expense;
    private List<Dept> depts;

    public Group(String groupId ) {
        this.groupId = groupId;
        this.members = new ArrayList<>();
        this.expense = new ArrayList<>();
        this.depts = new ArrayList<>();
    }

    public void addMembers(Users member){
        members.add(member);
    }
    public void addExpenses(Expenses expenses){
        expense.add(expenses);
        splitExpense(expenses);
    }
    private void splitExpense(Expenses expenses){
        double amount =expenses.getAmount();
        Users paidBy=expenses.getPaidBy();
        for (Users users: expenses.getInvolvedUsers() ){
            if(!users.equals(paidBy)){
                depts.add(new Dept(users,paidBy, amount));
            }
        }
    }
    public void showBalances(){
        if(depts.isEmpty()){
            System.out.println("No balances to show");
            return;
        }
        for (Dept dept:depts){
            System.out.println(dept);
        }

    }

}
