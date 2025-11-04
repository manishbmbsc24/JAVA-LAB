abstract class Account {
    double balance;
    Account(double balance) { this.balance = balance; }
    abstract void calculateInterest();
}

class SavingsAccount extends Account {
    SavingsAccount(double balance) { super(balance); }
    void calculateInterest() {
        System.out.println("Savings Interest: " + (balance * 0.04));
    }
}

class CurrentAccount extends Account {
    CurrentAccount(double balance) { super(balance); }
    void calculateInterest() {
        System.out.println("Current Account has no interest.");
    }
}

public class Lab4_BankAccounts {
    public static void main(String[] args) {
        Account a1 = new SavingsAccount(5000);
        Account a2 = new CurrentAccount(8000);
        a1.calculateInterest();
        a2.calculateInterest();
    }
}
