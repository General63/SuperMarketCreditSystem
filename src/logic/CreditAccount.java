package logic;

import java.util.ArrayList;
import java.util.List;

public class CreditAccount {
    private Customer customer;
    private double creditLimit;
    private double currentDebt;
    private List<CreditTransaction> history;

    public CreditAccount(Customer customer, double creditLimit) {
        this.customer = customer;
        this.creditLimit = creditLimit;
        this.currentDebt = 0.0;
        this.history = new ArrayList<>();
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
        history.add(new CreditTransaction(date, "Credit Sale", items, amount, currentDebt));
        return true;
    }

    public boolean recordRepayment(double amount, String method, String ref, String date) {
        if (amount <= 0 || amount > currentDebt) {
            return false;
        }
        currentDebt -= amount;
        String details = method + (ref != null && !ref.isEmpty() ? " (Ref: " + ref + ")" : "");
        history.add(new CreditTransaction(date, "Repayment", details, amount, currentDebt));
        return true;
    }
}