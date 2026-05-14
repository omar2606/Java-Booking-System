
package com.mycompany.project_main;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;


public class Booking {    
    private String bookingId;
    private User user;
    private Vehicle vehicle;
    private Date start;
    private Date end;
    private Payable payment;
    private String startDate;
    private String endDate;
    SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");

    public Booking(Vehicle vehicle) {
        this.vehicle = vehicle;
    }
       
    public Booking(String bookingId, User user, Vehicle vehicle, String startDate, String endDate, Payable payment){
     
     this.bookingId = bookingId;
     this.user = user;
     this.vehicle = vehicle;
      try {
            this.start = sdf.parse(startDate); // parse string to Date
            this.end = sdf.parse(endDate);
        } catch (ParseException e) {
            e.printStackTrace();
            // You can also throw a RuntimeException if you want to stop execution
        }
     this.payment = payment;         
    }

    public Vehicle getVehicle() {
        return vehicle;
    }
    
    public Date getStart() {
        return start;
    }

    public Date getEnd() {
        return end;
    }
    
    public double calculateTotalcost() {
    try {
       
        if (start == null || end == null) {
            throw new IllegalArgumentException("Start date or end date cannot be null.");
        }
        
        if (end.before(start)) {
            throw new IllegalArgumentException("End date cannot be before start date.");
        }
     
        long rentalPeriod = end.getTime() - start.getTime();
        int days = (int) (rentalPeriod / (1000 * 60 * 60 * 24)) + 1;

        return vehicle.calculateRentalCost(days);

    } catch (IllegalArgumentException e) {
        System.out.println("Error: " + e.getMessage());
        return -1; 
    } catch (Exception e) {
        System.out.println("Unexpected error while calculating total cost.");
        return -1;
    }
}

    
        public void confirm( BookingSystem system ){
     if (!system.isAvailability(vehicle, start, end)) {
            return;
     }
            
     if( payment.paymentAccepted(calculateTotalcost()) ){
      System.out.println("Booking confirmed");
      vehicle.setAvailable(false);
        system.addBooking(this);
     }
        else {        
     System.out.println("Payment failed. Booking not confirmed.");
        }
    } 
  

    public void cancel(BookingSystem system){
        
     if (!system.getBookings().contains(this)) {
         System.out.println("Cannot cancel. Booking does not exist");
            return;
     } 
        
     if(payment.refund(calculateTotalcost())) {
      System.out.println("Booking canceled");
      vehicle.setAvailable(true);
      system.removeBooking(this);
    }
        else {
          System.out.println("Refund failed. Contact support.");
        }    
    }
    
    public void displayBookingDetails(){
        System.out.println("Booking's info is: ");
        System.out.println("Booking ID: "+ bookingId);
        System.out.println("User ID: "+ user);
        System.out.println("Vehicle ID: "+ vehicle);
        System.out.println("Start Date: "+ sdf.format(start));
        System.out.println("End Date: "+ sdf.format(end));
        System.out.println("Total Cost: "+ this.calculateTotalcost());
        System.out.println("Payment: "+ payment);

}
}


