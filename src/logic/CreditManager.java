/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logic;

/**
 *
 * @author Administrator
 */
import dao.CreditDAO;
import java.util.ArrayList;
public class CreditManager {
    private CreditDAO dao = new CreditDAO();
  private ArrayList<CreditAccount> accounts = new ArrayList<>();
    public CreditAccount findByNationalId(String nationalId){
        return dao.findAccountByNationalId(nationalId);
    
    }
    public boolean registerNewAccount(String nationalId, String name,String phone ,double limit){
        if (findByNationalId(nationalId) !=null){
            return false;
        }
        Customer newCustomer = new Customer(nationalId, name,phone);
        CreditAccount newAccount = new CreditAccount(newCustomer,limit);
        return dao.insertNewAccount(newAccount);
       
    }
    public boolean recordCreditPurchase(String nationalId, String items, double amount,String date){
     CreditAccount acc = findByNationalId(nationalId);
     if (acc==null){
         return false;
     }
     boolean ok = acc.recordPurchase(items, amount, date);
     if(ok){
     CreditTransaction tx = acc.getHistory().get(acc.getHistory().size()-1);
     return dao.saveTransactionAndUpdateBalance(nationalId, tx, acc.getCurrentBalance());
     }
     return false;
    }
    public boolean recordCustomerRepayment(String nationalId, double amount,String method,String ref,String date){
       CreditAccount acc = findByNationalId(nationalId);
       if (acc==null){
           return false;
       }
      boolean ok = acc.recordRepayment(amount,method,ref, date);
     if(ok){
     CreditTransaction tx = acc.getHistory().get(acc.getHistory().size()-1);
     return dao.saveTransactionAndUpdateBalance(nationalId, tx, acc.getCurrentBalance()); 
       
    } 
       return false;
    }
   
    public double getTotalShopCreditOwed(){
        double total = 0.0;
        return dao.getTotalShopDebt();
        
    }
        
        
    }

