/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import  java.sql.*;
import java.util.ArrayList;
import logic.*;

/**
 *
 * @author user
 */
public class CreditDAO {
    /*this method is to help save a new customer in our system-- it basically facilitates insertion of a new customer into the customers table in the database and it also creates their empty credit account in credit_accounts at the same time*/
    public boolean insertNewAccount(CreditAccount account){
   Connection conn = null;
   try{
       //the conn facilitates connection to the database
       
     conn = DatabaseConnection.getConnection();
     //the setAutoCommit turns of autosave so that both tables succeed or fail together
     conn.setAutoCommit(false);
     //this code is to facilitate insertion of data into the customers relation
     PreparedStatement ps1 = conn.prepareStatement("INSERT INTO customers(national_id,full_name,phone_number) VALUES(?,?,?)");
     ps1.setString(1, account.getCustomer().getnationalId());
     ps1.setString(2,account.getCustomer().getFullName());
     ps1.setString(3,account.getCustomer().getphoneNumber());
     ps1.executeUpdate();
     //this code is to facilitate insertion of data into credit_accounts
     PreparedStatement ps2 = conn.prepareStatement("INSERT INTO credit_accounts (national_id,credit_limit,current_balance) VALUES(?,?,0.0)");
     ps2.setString(1,account.getCustomer().getnationalId());
     ps2.setDouble(2,account.getCreditLimit());
     ps2.executeUpdate();
     //the code in the following line is to save both permanently once they receive a customer's new data
     conn.commit();
     
    
   }
   catch(SQLException e){
       //the if statement helps undo partial saves if an error happened--like a duplicate national id number
   if (conn != null){
   try{conn.rollback();}
    catch(SQLException ex){}
   }
   ///this helps print the error if it occurs to the netbeans output window so that one can debug easily
   e.printStackTrace();
  
   }
        return false;
    
    
   
    }
    
    //this method s to enable searches in mysql by national id
    public CreditAccount findAccountByNationalId(String nationalid){
    try(Connection conn = DatabaseConnection.getConnection()){
    //this is a join query to the database 
        String sql = "SELECT c.national_id,c.full_name,c.phone_number,a.account_id,a.credit_limit,a.current_balance FROM customers c JOIN credit_accounts a ON c.national_id = a.national_id WHERE c.national_id = ?";
        
        //preparation and execution 
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, nationalid);
        ResultSet rs = ps.executeQuery();
    
    //this enables us to check if a row exits
    if(!rs.next()){return null;}
    //code to read columns from rs
    String natId = rs.getString("national_id");
    String fullName = rs.getString("full_name");
    String phone = rs.getString("phone_number");
    int accountId = rs.getInt("account_id");
    double limit = rs.getDouble("credit_limit");
    double balance = rs.getDouble("current_balance");
    
    //rebuilding the Customer object
    Customer cust = new Customer(natId,fullName,phone);
    ArrayList<CreditTransaction > history = new ArrayList<>();
    PreparedStatement psTx = conn.prepareStatement("SELECT tx_type,amount,details,balance_after,tx_date FROM credit_transactions WHERE account_id = ? ORDER BY tx_id ASC");
    psTx.setInt(1, accountId);
    ResultSet rsTx = psTx.executeQuery();
    while(rsTx.next()){
    String type = rsTx.getString("tx_type");
    double amount = rsTx.getDouble("amount");
    String details = rsTx.getString("details");
    
    double balAfter = rsTx.getDouble("balance_after");
    String date = rsTx.getString("tx_date");
    
    if (type.equals("PURCHASE")){
    Creditpurchase  purchase = new Creditpurchase(date,amount,balAfter,details);
    history.add(purchase);
    }
    else{
    CreditRepayment repayment = new CreditRepayment(date,amount,balAfter,"Cash",details);
    history.add(repayment);
    }
    }
    return new CreditAccount(cust,limit,balance,history);
    }
    catch(SQLException e){
        e.printStackTrace();
            }
    return null;
    }
    
    
    
    //this code enables saving of a new purchase or repayment
    
    public boolean saveTransactionAndUpdateBalance(String nationalId,CreditTransaction tx,double newBalance){
    Connection conn = null;
    try{
    conn = DatabaseConnection.getConnection();
    //code in next line onwards facilitates finding a customer's account_id using their national id
    PreparedStatement psFind = conn.prepareStatement("SELECT account_id FROM credit_accounts WHERE national_id = ?");
    psFind.setString(1, nationalId);
    ResultSet rs = psFind.executeQuery();
    if(!rs.next()){
    return false;
    }
    int accountId = rs.getInt("account_id");
    //the code in the following line turns off auto commit so that both queries succeed or fail together 
    conn.setAutoCommit(false);
    //start of query A -- which is for insertion of new row into credit_transactions
    PreparedStatement psInsert = conn.prepareStatement("INSERT INTO credit_transactions(account_id,tx_type,amount,details,balance_after,tx_date) VALUES(?,?,?,?,?,?)");
    psInsert.setInt(1, accountId);
    psInsert.setString(2, tx.getType());
    psInsert.setDouble(3, tx.getAmount());
    psInsert.setString(4, tx.getDetails());
    psInsert.setDouble(5, tx.getBalanceAfter());
    psInsert.setString(6, tx.getDate());
    psInsert.executeUpdate();
    //start of query B which updates current_balance in credit_accounts
    PreparedStatement psUpdate = conn.prepareStatement("UPDATE  credit_accounts SET current_balance = ? WHERE account_id = ?");
    psUpdate.setDouble(1, newBalance);
    psUpdate.setInt(2, accountId);
    psUpdate.executeUpdate();
    
    // the code below commita changes permanently and return true 
    conn.commit();
    return true;
    
    
    }
    catch(SQLException e){
    if(conn != null){
    try{
        conn.rollback();}
    catch(SQLException ex){
    ex.printStackTrace();
    }
    
    }
    e.printStackTrace();
    return false;
    }
    }
    
    // this method calculates the total uncollected credit across the entire supermarket
    public double getTotalShopDebt(){
    try(Connection conn = DatabaseConnection.getConnection()){
        PreparedStatement ps = conn.prepareStatement("SELECT COALESCE(SUM(current_balance),0)FROM credit_accounts");
        ResultSet rs = ps.executeQuery();
        if(rs.next()){
        return rs.getDouble(1);
        }
    }
    catch(SQLException e){
        
      e.printStackTrace();
    }
        
       return 0.0; 
    }
    
    
}  
    


