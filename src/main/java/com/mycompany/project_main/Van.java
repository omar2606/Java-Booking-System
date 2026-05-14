/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.project_main;

/**
 *
 * @author DELL
 */
public class Van extends Vehicle {
    private double CargoCapacity;
    private int NumberOfSeats;

    public Van(String vehicleId, String brand, double rentalPricePerDay, boolean isAvailable,int days ,double cargoCapacity, int numberOfSeats) {
        super(vehicleId, brand, rentalPricePerDay, isAvailable,days);
        this.CargoCapacity = cargoCapacity;
        this.NumberOfSeats = numberOfSeats;
    }

    @Override
    public void displayDetails() {
        super.DisplayDetails();
        System.out.println("Cargo Capacity: " + CargoCapacity);
        System.out.println("Number of Seats: " + NumberOfSeats);
    }
    
}



