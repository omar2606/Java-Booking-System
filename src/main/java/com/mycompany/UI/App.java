package com.mycompany.UI;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class App extends Application {

    private Stage stage;
    private MainController controller = new MainController();

    @Override
    public void start(Stage primaryStage) {
        this.stage = primaryStage;
        stage.setTitle("Car Rental System");
        stage.setScene(roleScene());
        stage.show();
    }

    /* ================= ROLE SELECTION ================= */

    private Scene roleScene() {
        Label title = new Label("Car Rental System");
        title.setStyle("-fx-font-size: 26px;" +"-fx-font-weight: bold;");
        Label subtitle = new Label("Please choose how you want to continue");
        subtitle.setStyle("-fx-font-size: 14px;" +"-fx-text-fill: #555;");
        
        Button customer = new Button("Customer");
        Button manager = new Button("Manager");
        customer.setPrefWidth(200);
        manager.setPrefWidth(200);
        
        customer.setStyle("-fx-font-size: 15px;" +"-fx-background-color: #1976d2;" +"-fx-text-fill: white;");

        manager.setStyle("-fx-font-size: 15px;" +"-fx-background-color: #388e3c;" +"-fx-text-fill: white;");

        customer.setOnAction(e -> stage.setScene(customerLoginScene()));
        manager.setOnAction(e -> stage.setScene(managerLoginScene()));
        
        VBox buttonsBox = new VBox(15, customer, manager);
        buttonsBox.setAlignment(Pos.CENTER);

        // Main layout
        VBox root = new VBox(25, title, subtitle, buttonsBox);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-padding: 40;" +"-fx-background-color: linear-gradient(to bottom, #f5f7fa, #c3cfe2);");

        return new Scene(root, 500, 500);
    }

    /* ================= LOGIN ================= */
    
    //for customer  
    private Scene customerLoginScene() {
        
        // Title
        Label title = new Label("Customer Login");
        title.setStyle("-fx-font-size: 24px;" +"-fx-font-weight: bold;");
        
        // subtitle
        Label subtitle = new Label("Enter your details to continue");
        subtitle.setStyle("-fx-text-fill: #666;" +"-fx-font-size: 13px;");
        
        TextField name = new TextField();
        name.setPromptText("Full Name");
        
        TextField phone = new TextField();
        phone.setPromptText("Phone Number");
        
        TextField email = new TextField();
        email.setPromptText("Email");
        
        name.setMaxWidth(250);
        phone.setMaxWidth(250);
        email.setMaxWidth(250);        
        
                
        Button login = new Button("Login");
        login.setPrefWidth(250);
        login.setStyle(
        "-fx-font-size: 15px;" +
        "-fx-background-color: #1976d2;" +
        "-fx-text-fill: white;"
        );
        
        login.setOnAction(e -> {
            controller.loginAsCustomer("CUST-" + System.currentTimeMillis(),name.getText(),phone.getText(),email.getText(),"pass");
            stage.setScene(customerHome());
        });
        
        Button Back = new Button("Back");
        Back.setPrefWidth(250);
        Back.setStyle(
        "-fx-font-size: 15px;" +
        "-fx-background-color: #1976d2;" +
        "-fx-text-fill: white;"
        );
        Back.setOnAction(e-> stage.setScene(roleScene()) );

        VBox root = new VBox(10,title, subtitle ,new Label("Name"), name,new Label("Phone"), phone,new Label("Email"), email,login , Back);
        root.setPadding(new Insets(20));

        return new Scene(root, 500, 500);
    }

    //For Manager 
    private Scene managerLoginScene() {
        
        // Title
        Label title = new Label("Manager Access");
        title.setStyle(
        "-fx-font-size: 24px;" +
        "-fx-font-weight: bold;"
        );

        Label subtitle = new Label("Enter manager password to continue");
        subtitle.setStyle(
            "-fx-font-size: 13px;" +
            "-fx-text-fill: #666;"
        );
        
        
        PasswordField pass = new PasswordField();
        pass.setPromptText("Manager Password");
        pass.setMaxWidth(250);
        
        Button login = new Button("Login");
        login.setPrefWidth(250);
        login.setStyle(
        "-fx-font-size: 15px;" +
        "-fx-background-color: #1976d2;" +
        "-fx-text-fill: white;"
        );
     
        Button Back = new Button("Back");
        Back.setPrefWidth(250);
        Back.setStyle(
        "-fx-font-size: 14px;" +
        "-fx-background-color: #eeeeee;"
        );
        Back.setOnAction(e-> stage.setScene(roleScene()));
        
        
        login.setOnAction(e -> {
            if (pass.getText().equals("1234")) {
                controller.loginAsManager( "M1", "Manager", "000","manager@sys.com", "1234");
                stage.setScene(managerHome());
            }
        });

        // Buttons container
        VBox buttons = new VBox(10, login, Back);
        buttons.setAlignment(Pos.CENTER);

        // Main layout
        VBox root = new VBox(20, title, subtitle, pass, buttons);
        root.setAlignment(Pos.CENTER);
        root.setStyle(
        "-fx-padding: 40;" +
        "-fx-background-color: linear-gradient(to bottom, #fffde7, #ffe082);"
        );

        return new Scene(root, 500, 500);
    }

    /* ================= CUSTOMER ================= */

    private Scene customerHome() {
        //title
        Label title = new Label("Customer Dashboard");
        title.setStyle(
        "-fx-font-size: 24px;" +
        "-fx-font-weight: bold;"
        );
        
        //sub title
        Label subtitle = new Label("What would you like to do?");
        subtitle.setStyle(
        "-fx-font-size: 14px;" +
        "-fx-text-fill: #666;"
        );
        
        Button book = new Button("Book Vehicle");
        book.setPrefWidth(260);
        book.setStyle(
        "-fx-font-size: 15px;" +
        "-fx-background-color: #1976d2;" +
        "-fx-text-fill: white;"
        );
        

        Button cancel = new Button("Cancel Booking");
        cancel.setPrefWidth(260);
        cancel.setStyle(
        "-fx-font-size: 14px;" +
        "-fx-background-color: #eeeeee;"
        );

        
        Button logout = new Button("Logout");
        logout.setPrefWidth(260);
        logout.setStyle(
        "-fx-font-size: 14px;" +
        "-fx-background-color: #f5f5f5;"
        );

        
        book.setOnAction(e -> stage.setScene(bookingScene()));
        cancel.setOnAction(e -> controller.cancelBooking());
        logout.setOnAction(e -> stage.setScene(roleScene()));
        
        // Buttons container
        VBox buttons = new VBox(12, book, cancel, logout);
        buttons.setAlignment(Pos.CENTER);

        // Main layout
        VBox root = new VBox(25, title, subtitle, buttons);
        root.setAlignment(Pos.CENTER);
        root.setStyle(
            "-fx-padding: 40;" +
            "-fx-background-color: linear-gradient(to bottom, #e8f5e9, #c8e6c9);"
        );

        return new Scene(root, 500, 500);
    }

    private Scene bookingScene() {

    // Title
    Label title = new Label("Book a Vehicle");
    title.setStyle(
            "-fx-font-size: 24px;" +
            "-fx-font-weight: bold;"
    );

    Label subtitle = new Label("Choose rental period and payment method");
    subtitle.setStyle(
            "-fx-font-size: 13px;" +
            "-fx-text-fill: #666;"
    );

    // Choose vehicle
    ComboBox<String> Vehicle = new ComboBox<>();
    Vehicle.getItems().addAll("Car", "Van", "Bike");
    Vehicle.setPromptText("Select Vehicle");
    Vehicle.setMaxWidth(250);
    
    ComboBox<String> carType = new ComboBox<>();
    carType.getItems().addAll("Kia", "Porsche", "Fiat", "BMW", "Mercedes");
    carType.setPromptText("Select Car Brand");
    carType.setMaxWidth(250);
    carType.setVisible(false);

    Vehicle.setOnAction(e -> {
        if ("Car".equals(Vehicle.getValue())) {
            carType.setVisible(true);
        } else {
            carType.setVisible(false);
        }
    });

     

    // Dates
    TextField start = new TextField();
    start.setPromptText("Start Date (dd-MM-yyyy)");
    start.setMaxWidth(250);

    TextField end = new TextField();
    end.setPromptText("End Date (dd-MM-yyyy)");
    end.setMaxWidth(250);

    // Payment method
    ComboBox<String> pay = new ComboBox<>();
    pay.getItems().addAll("Cash", "Visa");
    pay.setPromptText("Select Payment Method");
    pay.setMaxWidth(250);

    // Cash field
    TextField receiptField = new TextField();
    receiptField.setPromptText("Receipt Number");
    receiptField.setMaxWidth(250);
    receiptField.setVisible(false);

    // Visa fields
    TextField cardNumberField = new TextField();
    cardNumberField.setPromptText("Card Number (16 digits)");
    cardNumberField.setMaxWidth(250);

    TextField cardNameField = new TextField();
    cardNameField.setPromptText("Card Holder Name");
    cardNameField.setMaxWidth(250);

    TextField expiryField = new TextField();
    expiryField.setPromptText("Expiry Date (MM/yy)");
    expiryField.setMaxWidth(250);

    VBox visaBox = new VBox(8, cardNumberField, cardNameField, expiryField);
    visaBox.setAlignment(Pos.CENTER);
    visaBox.setVisible(false);

    // Buttons
    Button confirm = new Button("Confirm Booking");
    confirm.setPrefWidth(250);
    confirm.setStyle(
            "-fx-font-size: 15px;" +
            "-fx-background-color: #1976d2;" +
            "-fx-text-fill: white;"
    );

    Button back = new Button("Back");
    back.setPrefWidth(250);
    back.setStyle(
            "-fx-font-size: 14px;" +
            "-fx-background-color: #eeeeee;"
    );
    back.setOnAction(e -> stage.setScene(customerHome()));

    // Payment selection behavior
    pay.setOnAction(e -> {
        if (pay.getValue() == null) return;
        boolean isCash = pay.getValue().equals("Cash");
        receiptField.setVisible(isCash);
        visaBox.setVisible(!isCash);
    });

    // Confirm action
    confirm.setOnAction(e -> {

        if (pay.getValue() == null) return;

        // Payment
        if (pay.getValue().equals("Cash")) {
            if (receiptField.getText().isEmpty()) return;
            controller.selectCashPayment(receiptField.getText());
        } else {
            if (cardNumberField.getText().isEmpty()
                    || cardNameField.getText().isEmpty()
                    || expiryField.getText().isEmpty()) return;

            controller.selectVisaPayment(
                    cardNumberField.getText(),
                    cardNameField.getText(),
                    expiryField.getText()
            );
        }

        // Vehicle
        if (Vehicle.getValue() == null) return;
        switch (Vehicle.getValue()) {
            case "Car" ->
                    controller.createCar("C-" + System.currentTimeMillis(),
                            "Toyota", 500, true, 1, "Automatic");

            case "Bike" ->
                    controller.createBike("B-" + System.currentTimeMillis(),
                            "Trinix", 100, true, 1, true);

            case "Van" ->
                    controller.createVan("V-" + System.currentTimeMillis(),
                            "V-Class", 1000, true, 1, 200, 4);
        }

        controller.createBooking(
                "B-" + System.currentTimeMillis(),
                start.getText(),
                end.getText()
        );

        controller.confirmBooking();
    });

    // Form
    VBox form = new VBox(12,Vehicle,carType,start,end,pay,receiptField,visaBox,confirm,back);
    form.setAlignment(Pos.CENTER);

    // Root
    VBox root = new VBox(20, title, subtitle, form);
    root.setAlignment(Pos.CENTER);
    root.setStyle(
            "-fx-padding: 40;" +
            "-fx-background-color: linear-gradient(to bottom, #ffffff, #e1f5fe);"
    );

    return new Scene(root, 500, 500);
}


    /* ================= MANAGER ================= */

    private Scene managerHome() {
        // Title
        Label title = new Label("Manager Dashboard");
        title.setStyle(
            "-fx-font-size: 24px;" +
            "-fx-font-weight: bold;"
        );

        // Subtitle / Instruction
        Label subtitle = new Label("Manage your vehicles below");
        subtitle.setStyle(
            "-fx-font-size: 14px;" +
            "-fx-text-fill: #666;"
        );

        // Buttons
        Button addVehicle = new Button("Add Vehicle");
        Button removeVehicle = new Button("Remove Vehicle");
        Button logout = new Button("Logout");

        // Highlight the 'Add Vehicle' button
        addVehicle.setStyle(
            "-fx-font-size: 15px;" +
            "-fx-background-color: #388e3c;" +
            "-fx-text-fill: white;"
        );

        // 'Remove Vehicle' style
        removeVehicle.setStyle(
            "-fx-font-size: 15px;" +
            "-fx-background-color: #1976d2;" +
            "-fx-text-fill: white;"
        );

        // 'Logout' button style
        logout.setStyle(
            "-fx-font-size: 14px;" +
            "-fx-background-color: #eeeeee;" +
            "-fx-text-fill: black;"
        );

        // Button actions
        addVehicle.setOnAction(e -> stage.setScene(addVehicleScene()));
        removeVehicle.setOnAction(e -> stage.setScene(removeVehicleScene()));  // Implement remove vehicle scene
        logout.setOnAction(e -> stage.setScene(roleScene()));

        // Button container with space
        VBox buttonsBox = new VBox(15, addVehicle, removeVehicle, logout);
        buttonsBox.setAlignment(Pos.CENTER);

        // Main layout container
        VBox root = new VBox(20, title, subtitle, buttonsBox);
        root.setAlignment(Pos.CENTER);
        root.setStyle(
            "-fx-padding: 40;" +
            "-fx-background-color: linear-gradient(to bottom, #ffffff, #e3f2fd);"
        );

        return new Scene(root, 500, 500);
    }
    
    private Scene removeVehicleScene() {
    // Title
    Label title = new Label("Remove a Vehicle");
    title.setStyle(
        "-fx-font-size: 24px;" +
        "-fx-font-weight: bold;"
    );

    // Instruction
    Label subtitle = new Label("Select a vehicle to remove");
    subtitle.setStyle(
        "-fx-font-size: 14px;" +
        "-fx-text-fill: #666;"
    );
        
    TextField id = new TextField();
    id.setPromptText("Vehicle ID");
    id.setMaxWidth(250);

    
    
    
    
    // List of vehicles (this will be dynamic later)
    ComboBox<String> vehicleList = new ComboBox<>();
    vehicleList.getItems().addAll("Car", "Van", "Bike"); // Dynamic list should be here
    vehicleList.setPromptText("Select Vehicle");
    vehicleList.setMaxWidth(250);

    // Remove button
    Button removeButton = new Button("Remove Vehicle");
    removeButton.setStyle(
        "-fx-font-size: 15px;" +
        "-fx-background-color: #d32f2f;" +
        "-fx-text-fill: white;"
    );

    removeButton.setOnAction(e -> {
        String selectedVehicle = vehicleList.getValue();
        if (selectedVehicle != null) {
            // Call the controller to remove the vehicle
            controller.removeVehicle(selectedVehicle);
            stage.setScene(managerHome()); // Go back to the main dashboard
        }
    });

    // Back button
    Button backButton = new Button("Back");
    backButton.setStyle(
        "-fx-font-size: 14px;" +
        "-fx-background-color: #eeeeee;"
    );
    backButton.setOnAction(e -> stage.setScene(managerHome()));

    // Layout
    VBox layout = new VBox(20, title, subtitle, id ,vehicleList, removeButton, backButton);
    layout.setAlignment(Pos.CENTER);
    layout.setStyle(
        "-fx-padding: 40;" +
        "-fx-background-color: linear-gradient(to bottom, #ffffff, #e3f2fd);"
    );

    return new Scene(layout, 500, 500);
}

    private Scene addVehicleScene() {
        
        // Title
        Label title = new Label("Add New Vehicle");
        title.setStyle(
                "-fx-font-size: 24px;" +
                "-fx-font-weight: bold;"
        );
        //subtitle
        Label subtitle = new Label("Enter vehicle details below");
        subtitle.setStyle(
                "-fx-font-size: 14px;" +
                "-fx-text-fill: #666;"
        );
        
        
        TextField id = new TextField();
        id.setPromptText("Vehicle ID");
        id.setMaxWidth(250);
        
        ComboBox<String> type = new ComboBox<>();
        type.getItems().addAll("Car", "Bike", "Van");
        type.setPromptText("Select Vehicle Type");
        type.setMaxWidth(250);
        
        

        Button add = new Button("Add Vehicle");
        add.setPrefWidth(250);
            add.setStyle(
                    "-fx-font-size: 15px;" +
                    "-fx-background-color: #388e3c;" +
                    "-fx-text-fill: white;"
            );
        
        // Back button
        Button back = new Button("Back");
        back.setPrefWidth(250);
        back.setStyle(
                "-fx-font-size: 14px;" +
                "-fx-background-color: #eeeeee;"
        );
        back.setOnAction(e -> stage.setScene(managerHome()));    
            
            
            
            
        add.setOnAction(e -> {
            switch (type.getValue()) {
                case "Car" ->
                        controller.createCar(id.getText(), "Toyota", 500, true, 3, "Auto");
                case "Bike" ->
                        controller.createBike(id.getText(), "Bike", 100, true, 3, true);
                case "Van" ->
                        controller.createVan(id.getText(), "Van", 1000, true, 3,5, 200);
            }
            stage.setScene(managerHome());
        });

         // Form
        VBox form = new VBox(12, id, type, add, back);
        form.setAlignment(Pos.CENTER);

        // Root
        VBox root = new VBox(20, title, subtitle, form);
        root.setAlignment(Pos.CENTER);
        root.setStyle(
                "-fx-padding: 40;" +
                "-fx-background-color: linear-gradient(to bottom, #ffffff, #ede7f6);"
        );
        return new Scene(root, 500, 500);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
