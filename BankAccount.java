package BankManagement;


abstract class BankAccount {

    private String accountNumber;
    private String accountHolderName;
    private double balance;

    BankAccount(String accNo, String name) {
        accountNumber = accNo;
        accountHolderName = name;
        balance = 0.0;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amt) {
        if (amt > 0) {
            balance = balance + amt;
            System.out.println("Amount deposited: " + amt);
        } else {
            System.out.println("Invalid deposit amount");
        }
    }

    public void withdraw(double amt) {
        if (amt > 0 && amt <= balance) {
            balance = balance - amt;
            System.out.println("Amount withdrawn: " + amt);
        } else {
            System.out.println("Withdrawal not possible");
        }
    }

    protected void setBalance(double bal) {
        balance = bal;
    }

    abstract String getAccountDetails();
}
