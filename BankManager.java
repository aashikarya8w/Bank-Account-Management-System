package BankManagement;

import java.util.ArrayList;


class BankManager {

    public static void main(String args[]) {

        ArrayList<BankAccount> list = new ArrayList<>();

        BankAccount sa = new SavingsAccount("101", "Aashik", 0.02);
        BankAccount ca = new CheckingAccount("202", "Amit", 500);

        list.add(sa);
        list.add(ca);

        System.out.println("Account Details:");
        for (BankAccount b : list) {
            System.out.println(b.getAccountDetails());
        }

        sa.deposit(200);
        ca.withdraw(100);

        if (sa instanceof SavingsAccount) {
            SavingsAccount s = (SavingsAccount) sa;
            s.applyInterest();
        }

        System.out.println("\nAfter Transactions:");
        for (BankAccount b : list) {
            System.out.println(b.getAccountDetails());
        }
    }
}
