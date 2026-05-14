
package com.mycompany.project_main;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Customer extends User{
    private String email;
    private String password;
    
    SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
    
    public Customer(String userId, String name, String phone,String email, String password) {
      super(userId, name, phone);
      this.email = email;
      this.password = password;
       sdf.setLenient(false);
    }
    
    
    public void displayUserDetails(){
        System.out.println("Customer's info is: ");
        super.DisplayUserDetails();
        System.out.println("Email: "+ email);
        
    }
    
    public void makeBooking(BookingSystem system,Vehicle vehicle,String start ,String end){
        try {
            Date startDate = sdf.parse(start);
            Date endDate   = sdf.parse(end);

            if (system.isAvailability(vehicle, startDate, endDate)) {
                System.out.println(
                        super.toString() + " wants to book vehicle " + vehicle.vehicleId
                );
            }
            else {
                System.out.println("Vehicle is not Available");
            }
              } catch (ParseException e) {
            System.out.println("Invalid date format.");
            System.out.println("Please use this format: dd-MM-yyyy");
        }
    }
    
    public void cancelBooking(Vehicle vehicle){
        if (!vehicle.available){
            System.out.println( super.toString()+ " want to cancel the booking for vehicle "+ vehicle.vehicleId);
        }
            else {
                System.out.println("Vehicle was already available");
            }
    }
  
   
  }
