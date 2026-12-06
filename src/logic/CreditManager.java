package logic;

import java.util.HashMap;
import java.util.Map;

public class CreditManager {
    private Map<String, CreditAccount> accounts = new HashMap<>();

    // 3-argument version (used by CreditDashboardUI)
    public void registerNewAccount(String nationalId, String fullName, double creditLimit) {
        registerNewAccount(nationalId, fullName, "", creditLimit);
    }

    // 4-argument version returning boolean (used by DaoTest)
    public boolean registerNewAccount(String nationalId, String fullName, String phoneNumber, double creditLimit) {
        if (accounts.containsKey(nationalId)) {
            return false;
        }
        Customer customer = new Customer(nationalId, fullName, phoneNumber);
        CreditAccount account = new CreditAccount(customer, creditLimit);
        accounts.put(nationalId, account);
        return true;
    }

    public CreditAccount findByNationalId(String nationalId) {
        return accounts.get(nationalId);
    }

    public boolean recordCreditPurchase(String nationalId, String items, double amount, String date) {
        CreditAccount account = findByNationalId(nationalId);
        if (account == null) {
            return false;
        }
        return account.recordPurchase(items, amount, date);
    }

    public boolean recordCustomerRepayment(String nationalId, double amount, String method, String ref, String date) {
        CreditAccount account = findByNationalId(nationalId);
        if (account == null) {
            return false;
        }
        return account.recordRepayment(amount, method, ref, date);
    }

    public double getTotalShopCreditOwed() {
        double total = 0.0;
        for (CreditAccount acc : accounts.values()) {
            total += acc.getCurrentDebt();
        }
        return total;
    }
}