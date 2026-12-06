package logic;

import java.util.ArrayList;
import java.util.List;

public class CreditAccount {
    private Customer customer;
    private double creditLimit;
    private double currentDebt;
    private List<CreditTransaction> history;

    // 2-argument constructor (used when registering a new customer)
    public CreditAccount(Customer customer, double creditLimit) {
        this.customer = customer;
        this.creditLimit = creditLimit;
        this.currentDebt = 0.0;
        this.history = new ArrayList<>();
    }

    // 4-argument constructor (used by CreditDAO when loading from MySQL)
    public CreditAccount(Customer customer, double creditLimit, double currentDebt, List<CreditTransaction> history) {
        this.customer = customer;
        this.creditLimit = creditLimit;
        this.currentDebt = currentDebt;
        this.history = (history != null) ? history : new ArrayList<>();
    }

    public Customer getCustomer() {
        return customer;
    }

    public double getCreditLimit() {
        return creditLimit;
    }

    public double getCurrentDebt() {
        return currentDebt;
    }

    public double getCurrentBalance() {
        return currentDebt;
    }

    public double getAvailableCredit() {
        return creditLimit - currentDebt;
    }

    public List<CreditTransaction> getHistory() {
        return history;
    }

    public boolean recordPurchase(String items, double amount, String date) {
        if (amount <= 0 || amount > getAvailableCredit()) {
            return false;
        }
        currentDebt += amount;
        history.add(new Creditpurchase(date, amount, currentDebt, items));
        return true;
    }

    public boolean recordRepayment(double amount, String method, String ref, String date) {
        if (amount <= 0 || amount > currentDebt) {
            return false;
        }
        currentDebt -= amount;
        history.add(new CreditRepayment(date, amount, currentDebt, method, ref));
        return true;
    }
}