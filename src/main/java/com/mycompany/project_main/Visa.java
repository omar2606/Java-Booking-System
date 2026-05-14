
package com.mycompany.project_main;


import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Visa implements Payable {
    private String cardNumber;
    private String name;
    private String expiryDate;

    
    public Visa(String cardNumber, String name, String expiryDate) {
        this.cardNumber = cardNumber;
        this.name = name;
        this.expiryDate = expiryDate;
    }

    


    @Override
    public boolean paymentAccepted(double amount) {
     
        if (!isValidCardNumber()) {
            System.out.println("Visa payment FAILED: Invalid card number.");
            return false;
        }

        if (isExpired()) {
            System.out.println("Visa payment FAILED: Card is expired.");
            return false;
        }
        if(amount <=0.0){
            return false;
        }
        
        else if(amount > 0.0){
        System.out.println("Visa: Payment of $" + amount + " accepted.");
        } 
        return true;
    }

    @Override
    public boolean refund(double amount) {
        System.out.println("Visa: Refund of $" + amount + " processed.");
        return true;  
    }
    
    @Override
    public String toString(){
        return this.getClass().getSimpleName();
    }
    
    private boolean isValidCardNumber() {
        
        try {
       
        if (cardNumber == null) {
            throw new IllegalArgumentException("Card Number cannot be null.");
        }
        
        
        return cardNumber != null && cardNumber.length() == 16;
        
    }catch (IllegalArgumentException e) {
        System.out.println("Error: " + e.getMessage());
        return false; 
    } catch (Exception e) {
        System.out.println("Unexpected error while calculating total cost.");
        return false;
    }
    }

    private boolean isExpired() {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("MM/yy");
            sdf.setLenient(false);
            Date expiry = sdf.parse(expiryDate);

            return expiry.before(new Date());
        } catch (Exception e) {
            return true; 
  }
 }
}
