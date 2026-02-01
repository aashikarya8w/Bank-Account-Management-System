package BankManagement;


class SavingsAccount extends BankAccount {

    private double interestRate;

    SavingsAccount(String accNo, String name, double rate) {
        super(accNo, name);
        interestRate = rate;
    }

    public void applyInterest() {
        double interest = getBalance() * interestRate;
        setBalance(getBalance() + interest);
        System.out.println("Interest added: " + interest);
    }

    @Override
    String getAccountDetails() {
        return "Savings Account " + getAccountNumber() +
                " Balance: " + getBalance() +
                " Interest Rate: " + (interestRate * 100) + "%";
    }
}
