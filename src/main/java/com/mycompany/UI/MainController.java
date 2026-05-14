package com.mycompany.UI;

import com.mycompany.project_main.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class MainController {
    private User currentUser;
    private Vehicle currentVehicle; // 🔑 KEY LINE
    private Payable currentPayment;
    private BookingSystem bookingSystem = new BookingSystem();
    private Booking currentBooking;

    public MainController() {
        // Default vehicle (for testing)
        currentVehicle = new Car("C001","Toyota",500,true,10,"Automatic");
    }
    
    // =====================
    // BOOKING CREATION
    // =====================S

    public boolean createBooking(String bookingId, String startDate, String endDate) {

        if (currentUser == null || currentVehicle == null || currentPayment == null) {
            return false;
        }

        currentBooking = new Booking(bookingId,currentUser,currentVehicle,startDate,endDate,currentPayment);

        return true;
    }

    // =====================
    // BOOKING CONFIRMATION
    // =====================

    public boolean confirmBooking() {
        if (currentBooking == null) {
            return false;
        }

        currentBooking.confirm(bookingSystem);
        return true;
    }
    
    // =====================
    // BOOKING CANCELLATION
    // =====================

    public boolean cancelBooking() {
        if (currentBooking == null) {
            return false;
        }

        currentBooking.cancel(bookingSystem);
        currentBooking = null;
        return true;
    }
    
    // =====================
    // BOOKING INFO
    // =====================

    public boolean hasBooking() {
        return currentBooking != null;
    }

    public double getBookingTotalCost() {
        if (currentBooking == null) {
            return -1;
        }
        return currentBooking.calculateTotalcost();
    }

    public List<Booking> getAllBookings() {
        return bookingSystem.getBookings();
    }
  
    // =====================
    // CUSTOMER ACTIONS
    // =====================
    public boolean customerMakeBooking(BookingSystem system, Vehicle vehicle,String startDate, String endDate) {

        if (!(currentUser instanceof Customer)) {
            return false;
        }

        ((Customer) currentUser).makeBooking(system, vehicle, startDate, endDate);
        return true;
    }

    public boolean customerCancelBooking(Vehicle vehicle) {
        if (!(currentUser instanceof Customer)) {
            return false;
        }

        ((Customer) currentUser).cancelBooking(vehicle);
        return true;
    }

    // =====================
    // MANAGER ACTIONS
    // =====================

    public boolean addVehicle(Vehicle v) {
        if (!(currentUser instanceof Manager)) {
            return false;
        }
        ((Manager) currentUser).addVehicle(v);
        return true;
    }

    public boolean removeVehicle(Vehicle v) {
        if (!(currentUser instanceof Manager)) {
            return false;
        }
        ((Manager) currentUser).removeVehicle(v);
        return true;
    }

    public List<Vehicle> getManagerVehicles() {
        if (!(currentUser instanceof Manager)) {
            return null;
        }
        return ((Manager) currentUser).getVehicles();
    }

    public void sortManagerVehiclesByPrice() {
        if (currentUser instanceof Manager) {
            ((Manager) currentUser).sortVehiclesByPrice();
        }
    }
    
    // =====================
    // USER MANAGEMENT
    // =====================

    public void loginAsManager(String userId, String name, String phone,String email, String password) {
        currentUser = new Manager(userId, name, phone, email, password);
    }

    public void loginAsCustomer(String userId, String name, String phone,String email, String password) {
        currentUser = new Customer(userId, name, phone, email, password);
    }
    
    public boolean isManager() {
        return currentUser instanceof Manager;
    }

    public boolean isCustomer() {
        return currentUser instanceof Customer;
    }

    public String getCurrentUserName() {
    return currentUser.toString();
    }

    public boolean hasUser() {
        return currentUser != null;
    }

    
    // PAYMENT METHOD SETUP q
    public void selectCashPayment(String receiptNumber) {
        currentPayment = new Cash(receiptNumber);
    }

    public void selectVisaPayment(String cardNumber, String name, String expiryDate) {
        currentPayment = new Visa(cardNumber, name, expiryDate);
    }
    
    public boolean refundPayment(double amount) {
    if (currentPayment == null) {
        return false;
    }
    return currentPayment.refund(amount);
    }
    
    // PAYMENT EXECUTION
    public boolean makePayment(double amount) {
        if (currentPayment == null) {
            System.out.println("No payment method selected.");
            return false;
        }
        return currentPayment.paymentAccepted(amount);
    }
  
    // Switch to Car
    public void createCar(String id, String brand, double price, boolean available,int days, String transmission) {
        currentVehicle = new Car(id, brand, price, available, days, transmission);
    }

    // Switch to Bike
    public void createBike(String id, String brand, double price, boolean available,int days,boolean hasCarrier) {
        currentVehicle = new Bike(id, brand, price, available, days, hasCarrier);
    }

    // Switch to Van
    public void createVan(String id, String brand, double price, boolean available,int days,int capacity, int maxLoad) {
        currentVehicle = new Van(id, brand, price, available, days ,capacity, maxLoad);
    }

    // Calculate cost 
    public double calculateCost(int days) {
        return currentVehicle.calculateRentalCost(days);
    }

    // Change availability
    public void setAvailability(boolean available) {
        currentVehicle.setAvailable(available);
    }

    // Get details (UI-friendly)
    public String getDetails() {
        return currentVehicle.toString();
    }

    // Temporary debug
    public void showDetailsInConsole() {
        currentVehicle.displayDetails();
    }
    
    public void removeVehicle(String vehicleId) {
    if (currentUser instanceof Manager) {
        Manager manager = (Manager) currentUser;
        for (Vehicle v : manager.getVehicles()) {
            if (v.getVehicleId().equals(vehicleId)) {
                manager.removeVehicle(v); // Remove the vehicle
                System.out.println("Vehicle removed: " + vehicleId);
                return;
            }
        }
    }
}

}

