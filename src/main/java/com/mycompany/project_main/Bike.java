
package com.mycompany.project_main;


public class Bike extends Vehicle {
     private boolean IncludeHelmet;

    public Bike(String vehicleId, String brand, double rentalPricePerDay, boolean Available,int days ,boolean includeHelmet) {
        super(vehicleId, brand, rentalPricePerDay, Available,days);
        this.IncludeHelmet = includeHelmet;
    }
    
    @Override
    public void displayDetails(){
       super.DisplayDetails();
       System.out.println("Helmet Included : "+ IncludeHelmet);
    }
    
}

