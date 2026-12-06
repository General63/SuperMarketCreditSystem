package logic;

import java.util.HashMap;
import java.util.Map;

public class CreditManager {
    private Map<String, CreditAccount> accounts = new HashMap<>();

    public void registerNewAccount(String nationalId, String fullName, double creditLimit) {
        Customer customer = new Customer(nationalId, fullName);
        CreditAccount account = new CreditAccount(customer, creditLimit);
        accounts.put(nationalId, account);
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
}