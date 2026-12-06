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

public class CreditAccount {
    private Customer customer;
    private double creditLimit;
    private double currentBalance;
    private ArrayList<CreditTransaction> history;
    
    //BRANDNEW ACCOUNT
    public CreditAccount(Customer customer, double creditLimit){
        this.customer=customer;
        this.creditLimit=creditLimit;
        this.currentBalance=0.0;
        this.history=new ArrayList<>();
    }
    //EXISTING ACCOUNT
    public CreditAccount(Customer customer, double creditLimit, double currentBalance, ArrayList<CreditTransaction>history){
        this.customer=customer;
        this.creditLimit=creditLimit;
        this.currentBalance=currentBalance;
        this.history=history;
    }
    public double getAvailableCredit(){
        return creditLimit-currentBalance;
         }
    public boolean canBorrow(double amount){
        return amount>0 &&(currentBalance + amount)<=creditLimit;
    }public boolean recordPurchase(String items, double amount,String date){
        if (!canBorrow(amount)){
            return false;
        }
        currentBalance+= amount;
        Creditpurchase p = new Creditpurchase(date,amount,currentBalance,items);
        history.add(p);
        return true;
    }
    public boolean recordRepayment(double amount,String method,String ref,String date){
        if (amount<=0 || amount > currentBalance){
            return false;
        }
        currentBalance -= amount;
        CreditRepayment r = new CreditRepayment(date, amount, currentBalance, method,ref);
        history.add(r);
        return true;
    }
    public Customer getCustomer(){
        return customer;
    }
    public double getCreditLimit(){
        return creditLimit;
    }
    public double getCurrentBalance(){
        return currentBalance;
    }
    public ArrayList<CreditTransaction> getHistory(){
        return history;
    }
    }
    
    

