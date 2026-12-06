package logic;

import java.util.HashMap;
import java.util.Map;

public class CreditManager {
    private Map<String, CreditAccount> accounts = new HashMap<>();

    public CreditManager() {
        // Pre-loaded sample account so you can test login right away
        registerNewAccount("12345678", "Alice Kamau", "0712345678", "pass123", 15000.0);
    }

    public void registerNewAccount(String nationalId, String fullName, double creditLimit) {
        registerNewAccount(nationalId, fullName, "", "1234", creditLimit);
    }

    public boolean registerNewAccount(String nationalId, String fullName, String phoneNumber, double creditLimit) {
        return registerNewAccount(nationalId, fullName, phoneNumber, "1234", creditLimit);
    }

    public boolean registerNewAccount(String nationalId, String fullName, String phoneNumber, String password, double creditLimit) {
        if (accounts.containsKey(nationalId)) {
            return false;
        }
        Customer customer = new Customer(nationalId, fullName, phoneNumber, password);
        CreditAccount account = new CreditAccount(customer, creditLimit);
        accounts.put(nationalId, account);
        return true;
    }

    // Login lookup: verifies details and returns the account (with the person's full name)
    public CreditAccount authenticateUser(String nationalId, String password) {
        CreditAccount account = accounts.get(nationalId);
        if (account != null && account.getCustomer().checkPassword(password)) {
            return account;
        }
        return null;
    }

    public CreditAccount findByNationalId(String nationalId) {
        return accounts.get(nationalId);
    }

    public boolean recordCreditPurchase(String nationalId, String items, double amount, String date) {
        CreditAccount account = findByNationalId(nationalId);
        return account != null && account.recordPurchase(items, amount, date);
    }

    public boolean recordCustomerRepayment(String nationalId, double amount, String method, String ref, String date) {
        CreditAccount account = findByNationalId(nationalId);
        return account != null && account.recordRepayment(amount, method, ref, date);
    }

    public double getTotalShopCreditOwed() {
        double total = 0.0;
        for (CreditAccount acc : accounts.values()) {
            total += acc.getCurrentDebt();
        }
        return total;
    }
}