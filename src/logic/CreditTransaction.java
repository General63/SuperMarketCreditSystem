/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logic;

/**
 *
 * @author user
 */

public abstract class CreditTransaction {
    private String date;
    private double amount;
    private double balanceAfter;
    
    public CreditTransaction(String date,double amount, double balanceAfter){
   this.date= date;
   this.amount=amount;
   this.balanceAfter=balanceAfter;
}
public String getDate(){
    return date;
}
public double getAmount(){
    return amount;
   
}
   public double getBalanceAfter(){
       return balanceAfter;
   }  
public abstract String getType();
public abstract String getDetails();
}