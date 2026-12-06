/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logic;

/**
 *
 * @author Administrator
 */
import java.util.ArrayList;
public class CreditManager {
  private ArrayList<CreditAccount> accounts = new ArrayList<>();
    public CreditAccount findByNationalId(String nationalId){
        for (CreditAccount acc : accounts){
            if(acc.getCustomer().getnationalId().equals(nationalId)){
                return acc;
                
           }
        }
    return null;
    }
    public boolean registerNewAccount(String nationalId, String name,String phone ,double limit){
        if (findByNationalId(nationalId) !=null){
            return false;
        }
        Customer newCustomer = new Customer(nationalId, name,phone);
        CreditAccount newAccount = new CreditAccount(newCustomer,limit);
        accounts.add(newAccount);
        return true;
    }
    public boolean recordCreditPurchase(String nationalId, String items, double amount,String date){
     CreditAccount acc = findByNationalId(nationalId);
     if (acc==null){
         return false;
     }
     return acc.recordPurchase(items, amount, date);
    }
    public boolean recordCustomerRepayment(String nationalId, double amount,String method,String ref,String date){
       CreditAccount acc = findByNationalId(nationalId);
       if (acc==null){
           return false;
       }
       return acc.recordRepayment(amount, method, ref,date);
    } 
    public double getTotalShopCreditOwed(){
        double total = 0.0;
        for(CreditAccount acc: accounts){
            total+=acc.getCurrentBalance();
        }
        return total;
    }
        
        
    }

