package edu.bank;
public interface Loan {
    double getInterestRate();
    void showDetails();
}

package edu.bank;
public class HomeLoan implements Loan {
    public double getInterestRate() { return 7.5; }
    public void showDetails() {
        System.out.println("Home Loan Interest Rate: " + getInterestRate() + "%");
    }
}

package edu.bank;
public class CarLoan implements Loan {
    public double getInterestRate() { return 9.2; }
    public void showDetails() {
        System.out.println("Car Loan Interest Rate: " + getInterestRate() + "%");
    }
}

import edu.bank.*;

public class Lab5_LoanDemo {
    public static void main(String[] args) {
        Loan l1 = new HomeLoan();
        Loan l2 = new CarLoan();
        l1.showDetails();
        l2.showDetails();
    }
}
