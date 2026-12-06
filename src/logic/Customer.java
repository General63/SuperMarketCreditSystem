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
    private String nationalId;
    private String fullName;
    private String phoneNumber;

   //these are constructors
    public Customer(String nationalId, String fullName, String phoneNumber) {
     if(fullName == null || fullName.equals("") ||nationalId == null || nationalId.equals("")){
         throw new IllegalArgumentException("Name and national Id required");
     }
        
        
        this.nationalId = nationalId;
        this.fullName = fullName;
        this.phoneNumber = phoneNumber;
    }

    public void setnationalId(String nationalId) {
        if(nationalId == null || nationalId.equals("")){
            throw new IllegalArgumentException("Phone number required");
        }
        this.nationalId = nationalId;
    }

    public String getnationalId() {
        return nationalId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getphoneNumber() {
        return phoneNumber;
    }
}
