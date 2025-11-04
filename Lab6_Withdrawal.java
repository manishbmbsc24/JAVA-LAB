class LowBalanceException extends Exception {
    LowBalanceException(String msg) { super(msg); }
}

class BankAccount {
    double balance = 1000;

    void withdraw(double amt) throws LowBalanceException {
        if (amt > balance)
            throw new LowBalanceException("Insufficient balance!");
        balance -= amt;
        System.out.println("Withdrawal successful. Remaining balance: " + balance);
    }
}

public class Lab6_Withdrawal {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount();
        try {
            acc.withdraw(1500);
        } catch (LowBalanceException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Transaction complete.");
        }
    }
}
