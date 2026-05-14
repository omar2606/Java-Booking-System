/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.project_main;

/**
 *
 * @author DELL
 */
public class Car extends Vehicle {
    private String transmissionType;

    public Car(String vehicleId, String brand, double rentalPricePerDay, boolean Available,int days ,String transmissionType) {
        super(vehicleId, brand, rentalPricePerDay, Available , days);
        this.transmissionType = transmissionType;
    }

    @Override
    public void displayDetails() {
        super.DisplayDetails();
        System.out.println("Transmission Type: " + transmissionType);
    }
    
}
