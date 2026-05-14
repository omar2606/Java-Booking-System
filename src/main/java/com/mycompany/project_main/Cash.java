
package com.mycompany.project_main;


public class Cash implements Payable {
    private String receiptNumber;

    public Cash(String receiptNumber) {
        this.receiptNumber = receiptNumber;
    }

    public String getReceiptNumber() { return receiptNumber; }

    @Override
    public boolean paymentAccepted(double amount) {
        
        if(amount <=0.0){
            return false;
        }
        else if(amount > 0.0){
        System.out.println("Cash: Payment of $" + amount + " received.");
        System.out.println("Receipt #" + receiptNumber + " issued.");}
        return true;
    }

    @Override
    public boolean refund(double amount) {
        System.out.println("Cash: Refund of $" + amount + " given.");
        return true;
    }
    
     @Override
    public String toString(){
        return this.getClass().getSimpleName();
    }
}
