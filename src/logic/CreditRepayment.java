/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logic;

/**
 *
 * @author Administrator
 */
public class CreditRepayment extends CreditTransaction{
    private String paymentMethod;
    private String referenceCode;
    
    public CreditRepayment(String date, double amount, double balanceAfter,String paymentMethod, String referenceCode){
        super(date, amount, balanceAfter);
        this.paymentMethod=paymentMethod;
        this.referenceCode=referenceCode;
    }
   @Override
    public String getType(){
        return"REPAYMENT";
    }
   @Override
    public String getDetails(){
        if("M-Pesa".equalsIgnoreCase(paymentMethod)){
            return "M-Pesa(" +referenceCode +")";
        }
        return "Cash";
    }
}
