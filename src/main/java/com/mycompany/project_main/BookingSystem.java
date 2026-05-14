/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.project_main;

/**
 *
 * @author dell
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Comparator;

public class BookingSystem {
    SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");

    public List<Booking> bookings = new ArrayList<>();
   

    public void addBooking(Booking booking) {        
        bookings.add(booking);
    }
    
    public void removeBooking(Booking booking) {        
        bookings.remove(booking);
    }
    
    public List<Booking> getBookings() {
        return bookings; 
    }

    public void displayAllBookings() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings have been made.");
            return;
        }

        for (Booking b : bookings) {
            b.displayBookingDetails();
            System.out.println("----------------------");
        }
    }
    
    public boolean isAvailability( Vehicle vehicle , Date start , Date end ){
        for (Booking b : bookings){
            if (b.getVehicle().equals(vehicle)) {
                boolean overlap = !(end.before(b.getStart()) || start.after(b.getEnd()));
                    if (overlap) {
                        System.out.println("This Vehicle is not available in this period");
                        System.out.println("It is booked from "+ sdf.format(b.getStart()) + " to "+ sdf.format(b.getEnd()));
                        return false;
                    }
            }
            
        }
        return true;
}
}
