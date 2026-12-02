/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logic;

/**
 *
 * @author user
 */
public class Customer {
    private String customerId;
    private String fullName;
    private String phoneNumber;

   //these are constructors
    public Customer(String customerId, String fullName, String phoneNumber) {
     if(fullName == null || fullName.equals("") ||phoneNumber == null || phoneNumber.equals("")){
         throw new IllegalArgumentException("Name and phone number required");
     }
        
        
        this.customerId = customerId;
        this.fullName = fullName;
        this.phoneNumber = phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        if(phoneNumber == null || phoneNumber.equals("")){
            throw new IllegalArgumentException("Phone number required");
        }
        this.phoneNumber = phoneNumber;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
}
