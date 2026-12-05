/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logic;

/**
 *
 * @author Administrator
 */
public class Creditpurchase extends CreditTransaction{
    private String itemsDescription;
    
    public Creditpurchase(String date, double amount, double balanceAfter, String itemsDescription){
        super(date, amount, balanceAfter);
        this.itemsDescription=itemsDescription;
    }
@Override
public String getType(){
   return "PURCHASE";
}
@Override
public String getDetails(){
    return itemsDescription;
}
}
