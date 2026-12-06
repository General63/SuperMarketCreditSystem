/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package test;
import dao.CreditDAO;
import logic.*;

/**
 *
 * @author user
 */
public class DaoTest {
    public static void main(String[] args) {
        CreditDAO dao = new CreditDAO();

// 1. Test saving a new customer
Customer c = new Customer("34567890", "John Kamau", "0712345678");
CreditAccount acc = new CreditAccount(c, 5000.0);
boolean inserted = dao.insertNewAccount(acc);
System.out.println("1. Inserted new account: " + inserted);

// 2. Test recording a credit purchase & updating balance
Creditpurchase p1 = new Creditpurchase("2026-12-06", 1200.0, 1200.0, "2kg Sugar, 1L Cooking Oil");
boolean txSaved = dao.saveTransactionAndUpdateBalance("34567890", p1, 1200.0);
System.out.println("2. Saved purchase & updated balance: " + txSaved);

// 3. Test loading the account & history back by National ID
CreditAccount loaded = dao.findAccountByNationalId("34567890");
System.out.println("3. Loaded Customer: " + loaded.getCustomer().getFullName());
System.out.println("   Current Balance: " + loaded.getCurrentBalance());
System.out.println("   Transactions count: " + loaded.getHistory().size());

// 4. Test total shop debt
System.out.println("4. Total Shop Debt: " + dao.getTotalShopDebt());
    
    
    CreditManager manager = new CreditManager();

boolean reg = manager.registerNewAccount("98765432", "Mary Wanjiku", "0722000111", 10000.0);
System.out.println("Manager Registered Mary: " + reg);

boolean pur = manager.recordCreditPurchase("98765432", "Maize Flour 2kg, Milk", 850.0, "2026-12-06");
System.out.println("Manager Recorded Purchase: " + pur);

boolean rep = manager.recordCustomerRepayment("98765432", 350.0, "M-Pesa", "QWE123XYZ", "2026-12-06");
System.out.println("Manager Recorded Repayment: " + rep);

CreditAccount mary = manager.findByNationalId("98765432");
System.out.println("Mary's Remaining Balance: " + mary.getCurrentBalance());
System.out.println("Updated Total Shop Debt: " + manager.getTotalShopCreditOwed());
}
}