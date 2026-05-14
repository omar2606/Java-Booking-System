
package com.mycompany.project_main;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Manager extends User{
    private String email;
    private String password;
     public List<Vehicle> vehicles = new ArrayList<>();
    
    public Manager(String userId, String name, String phone,String email, String password) {
      super(userId, name, phone);
      this.email = email;
      this.password = password;
    }
    

    public void displayUserDetails(){
        System.out.println("Manager's info is: ");
        super.DisplayUserDetails();
        System.out.println("Email: "+ email);
        
    } 
    
    public  void addVehicle(Vehicle v) {        
        vehicles.add(v);
    }
    
    public void removeVehicle(Vehicle v) {        
        vehicles.remove(v);
    }
    
  
    public void sortVehiclesByPrice() {
    vehicles.sort(Comparator.comparingDouble(Vehicle::getRentalPricePerDay).reversed());

    System.out.println("Vehicles sorted from expensive to cheapest:");
    for (Vehicle v : vehicles) {
        System.out.println(v + " - $" + v.getRentalPricePerDay());
   }
}
    
    public List<Vehicle> getVehicles() {
        return vehicles; 
    }
  
}
