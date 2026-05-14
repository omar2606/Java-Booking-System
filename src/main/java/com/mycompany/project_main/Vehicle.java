
package com.mycompany.project_main;

public abstract class Vehicle {
    // Encapsulated fields    
    String vehicleId;
    private String brand;
    private double rentalPricePerDay;
    boolean available;
    private int numberOfdays ;
    
    
    public double getRentalPricePerDay() {
        return rentalPricePerDay;
    }

    
    // Constructor
    public Vehicle(String vehicleId, String brand, double rentalPricePerDay, boolean isAvailable , int days) {
        this.vehicleId = vehicleId;
        this.brand = brand;
        this.rentalPricePerDay = rentalPricePerDay;
        this.available = isAvailable;
        this.numberOfdays = days ;
    } 
    public String getVehicleId() {
    return this.vehicleId;
}
    
    public void setAvailable(boolean Available) {
        this.available = Available;
    }

    public double calculateRentalCost(int days) 
    {
        return rentalPricePerDay * days;
    }
    
    
   

    void DisplayDetails(){ 
        System.out.println("The vehicle ID is "+ vehicleId ); 
        System.out.println("The vehicle Brand is "+ brand ); 
        System.out.println("The Rental Price Per Day is "+ rentalPricePerDay ); 
        System.out.println("Availability: "+ available ); 
    }
    public abstract void displayDetails();
    @Override
    public String toString(){
       return vehicleId; 
    }
}
