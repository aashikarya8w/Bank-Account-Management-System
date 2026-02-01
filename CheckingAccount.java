package BankManagement;


class CheckingAccount extends BankAccount {

    private double overdraftLimit;

    CheckingAccount(String accNo, String name, double limit) {
        super(accNo, name);
        overdraftLimit = limit;
    }

    @Override
    public void withdraw(double amt) {

        if (amt <= 0) {
            System.out.println("Invalid amount");
            return;
        }

        double newBal = getBalance() - amt;

        if (newBal >= -overdraftLimit) {
            setBalance(newBal);
            System.out.println("Withdrawal done: " + amt);
        } else {
            System.out.println("Overdraft limit exceeded");
        }
    }

    @Override
    String getAccountDetails() {
        return "Checking Account " + getAccountNumber() +
                " Balance: " + getBalance() +
                " Overdraft Limit: " + overdraftLimit;
    }
}
