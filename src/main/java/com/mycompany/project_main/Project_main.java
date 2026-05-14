

package com.mycompany.project_main;


public class Project_main {

    public static void main(String[] args) {
        BookingSystem bs = new BookingSystem();
        
        Vehicle vehicle1 = new Car ("V1", "Mercedes", 2000, true,10, "Automatic");
        Vehicle vehicle2 = new Bike ("V2", "Scott", 150, true, 6,false );
        Vehicle vehicle3 = new Van ("V3", "Toyota", 1500, false,3, 200, 8 );
         
        Customer customer1 = new Customer ("C1", "Omar", "01274462345","omar@gmail","*****");
        Customer customer2 = new Customer ("C2", "Ahmed", "01275532641","ahmed@gmail","*****");
        Manager manager1 = new Manager ("M1", "Zeyad", "01067710563","zeyad@gmail","*****");
        
        manager1.addVehicle(vehicle1);
        manager1.addVehicle(vehicle2);
        manager1.addVehicle(vehicle3);
            
//        manager1.sortVehiclesByPrice();

        customer1.makeBooking(bs,vehicle1,"20-12-2025","25-12-2025");
        Payable payment1 = new Cash("78234");
        Booking booking1 = new Booking("B1", customer1, vehicle1, "20-12-2025", "25-12-2025", payment1 ); 
        booking1.confirm(bs);
        System.out.println("---------------------");
        booking1.displayBookingDetails();
//        System.out.println("---------------------");
//        bs.displayAllBookings();
        System.out.println("=====================");
        customer1.cancelBooking(vehicle1);
        booking1.cancel(bs);
        System.out.println("=====================");
        
        customer2.makeBooking(bs,vehicle2,"26-12-2025","30-12-2025");
        Payable payment2 = new Visa("4080151515151515", "Ahmed Helmy", "11/26");
        Booking booking2 = new Booking("2", customer2, vehicle2, "26-12-2025", "30-12-2025", payment2 );
        booking2.confirm(bs);
        System.out.println("---------------------");
        booking2.displayBookingDetails();
//        System.out.println("---------------------");
//        bs.displayAllBookings();
        System.out.println("=====================");
        customer1.cancelBooking(vehicle2);
        booking2.cancel(bs);
//        bs.displayAllBookings();
        System.out.println("=====================");
        
        
        

    }
}
