package com.mycompany.mavenproject1;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class App extends Application {

    private final String predefinedPassword = "1234";
    private Stage primaryStage;
    private Scene roleSelectionScene;
    private Scene customerPortalScene;
    private Scene managerPasswordScene;
    private Scene homeCustomerScene;
    private Scene homeManagerScene;

    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;

        createRoleSelectionScene();
        createCustomerPortalScene();
        createManagerPasswordScene();
        createHomeScenes();

        primaryStage.setTitle("Car Rental System");
        primaryStage.setScene(roleSelectionScene);
        primaryStage.show();
    }

    private void createRoleSelectionScene() {
        Label titleLabel = new Label("Car Rental System");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 30));

        Label instructionLabel = new Label("Select Your Role:");
        instructionLabel.setFont(Font.font(16));

        Button customerBtn = createPrimaryButton("Customer");
        customerBtn.setOnAction(e -> primaryStage.setScene(customerPortalScene));

        Button managerBtn = createPrimaryButton("Manager");
        managerBtn.setOnAction(e -> primaryStage.setScene(managerPasswordScene));

        VBox buttonBox = new VBox(20, customerBtn, managerBtn);
        buttonBox.setAlignment(Pos.CENTER);

        VBox mainLayout = new VBox(30, titleLabel, instructionLabel, buttonBox);
        mainLayout.setAlignment(Pos.CENTER);
        mainLayout.setPadding(new Insets(50));
        mainLayout.setStyle("-fx-background-color: linear-gradient(to bottom, #f5f7fa, #c3cfe2);");

        roleSelectionScene = new Scene(mainLayout, 600, 500);
    }

    private void createCustomerPortalScene() {
        Label titleLabel = new Label("Customer Portal");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 26));

        Label instructionLabel = new Label("Please select an option:");
        instructionLabel.setFont(Font.font(15));

        Button loginBtn = createPrimaryButton("Login");
        loginBtn.setOnAction(e -> showUserForm());

        Button signupBtn = createPrimaryButton("Sign Up");
        signupBtn.setOnAction(e -> showUserForm());

        Button backBtn = createSecondaryButton("← Back");
        backBtn.setOnAction(e -> primaryStage.setScene(roleSelectionScene));

        VBox buttonBox = new VBox(20, loginBtn, signupBtn);
        buttonBox.setAlignment(Pos.CENTER);

        VBox mainLayout = new VBox(30, titleLabel, instructionLabel, buttonBox, backBtn);
        mainLayout.setAlignment(Pos.CENTER);
        mainLayout.setPadding(new Insets(40));
        mainLayout.setStyle("-fx-background-color: linear-gradient(to bottom, #ffffff, #e3f2fd);");

        customerPortalScene = new Scene(mainLayout, 600, 500);
    }

    private void createManagerPasswordScene() {
        Label titleLabel = new Label("Manager Access");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 26));

        Label instructionLabel = new Label("Enter Manager Password:");

        PasswordField passwordField = new PasswordField();
        passwordField.setPrefWidth(250);

        Label messageLabel = new Label();

        Button submitBtn = createPrimaryButton("Submit");
        submitBtn.setOnAction(e -> {
            if (predefinedPassword.equals(passwordField.getText())) {
                passwordField.clear();
                messageLabel.setText("");
                primaryStage.setScene(homeManagerScene);
            } else {
                messageLabel.setText("Incorrect password");
                messageLabel.setTextFill(Color.RED);
                passwordField.clear();
            }
        });

        Button backBtn = createSecondaryButton("← Back");
        backBtn.setOnAction(e -> primaryStage.setScene(roleSelectionScene));

        VBox formBox = new VBox(20, instructionLabel, passwordField, submitBtn, messageLabel, backBtn);
        formBox.setAlignment(Pos.CENTER);

        VBox mainLayout = new VBox(30, titleLabel, formBox);
        mainLayout.setAlignment(Pos.CENTER);
        mainLayout.setPadding(new Insets(40));
        mainLayout.setStyle("-fx-background-color: linear-gradient(to bottom, #fffde7, #ffe082);");

        managerPasswordScene = new Scene(mainLayout, 600, 500);
    }

    private void createHomeScenes() {
        VBox customerBox = new VBox(15);
        customerBox.setAlignment(Pos.CENTER);
        customerBox.setPadding(new Insets(40));
        customerBox.setStyle("-fx-background-color: linear-gradient(to bottom, #e8f5e9, #c8e6c9);");

        Button viewBtn = createPrimaryButton("View Vehicles");
        viewBtn.setOnAction(e -> primaryStage.setScene(createVehicleScene(false)));

        Button rentBtn = createPrimaryButton("Rent Vehicle");
        Button returnBtn = createPrimaryButton("Return Vehicle");

        Button logoutBtn = createSecondaryButton("Logout");
        logoutBtn.setOnAction(e -> primaryStage.setScene(roleSelectionScene));

        customerBox.getChildren().addAll(
                viewBtn,
                rentBtn,
                returnBtn,
                logoutBtn
        );

        ((Button) customerBox.getChildren().get(2))
                .setOnAction(e -> primaryStage.setScene(roleSelectionScene));

        homeCustomerScene = new Scene(customerBox, 400, 400);

        VBox managerBox = new VBox(15);
        managerBox.setAlignment(Pos.CENTER);
        managerBox.setPadding(new Insets(40));
        managerBox.setStyle("-fx-background-color: linear-gradient(to bottom, #ede7f6, #d1c4e9);");

        Button manageBtn = createPrimaryButton("Manage Vehicles");
        manageBtn.setOnAction(e -> primaryStage.setScene(createVehicleScene(true)));

        Button logoutBtn2 = createSecondaryButton("Logout");
        logoutBtn2.setOnAction(e -> primaryStage.setScene(roleSelectionScene));

        managerBox.getChildren().addAll(manageBtn, logoutBtn2);
        homeManagerScene = new Scene(managerBox, 400, 400);
    }

    private void showUserForm() {
        Stage formStage = new Stage();
        formStage.initOwner(primaryStage);

        Label title = new Label("Customer Information");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 22));

        TextField nameField = new TextField();
        TextField emailField = new TextField();
        TextField phoneField = new TextField();

        Label messageLabel = new Label();

        Button submitBtn = createPrimaryButton("Submit");
        submitBtn.setOnAction(e -> {
            if (nameField.getText().isEmpty()
                    || emailField.getText().isEmpty()
                    || phoneField.getText().isEmpty()) {
                messageLabel.setText("Invalid input");
                messageLabel.setTextFill(Color.RED);
                return;
            }
            formStage.close();
            primaryStage.setScene(homeCustomerScene);
        });

        Button backBtn = createSecondaryButton("← Back");
        backBtn.setOnAction(e -> formStage.close());

        VBox layout = new VBox(
                15,
                title,
                new Label("Name"), nameField,
                new Label("Email"), emailField,
                new Label("Phone"), phoneField,
                submitBtn,
                messageLabel,
                backBtn
        );

        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(30));
        layout.setStyle("-fx-background-color: linear-gradient(to bottom, #ffffff, #bbdefb);");

        formStage.setScene(new Scene(layout, 400, 450));
        formStage.show();
    }

    private Scene createVehicleScene(boolean withEditButtons) {
        VBox leftPane = new VBox(15);
        leftPane.setPadding(new Insets(20));
        
        
        
        ComboBox<String> typeBox = new ComboBox<>();
        typeBox.getItems().addAll("Car", "Van", "Bike");

        ComboBox<String> availabilityBox = new ComboBox<>();
        availabilityBox.getItems().addAll("Yes", "No");

        leftPane.getChildren().addAll(
                new HBox(10, new Label("Vehicle ID:"), new TextField()),
                new HBox(10, new Label("Vehicle Type:"), typeBox),
                new HBox(10, new Label("Availability:"), availabilityBox)
        );

        if (withEditButtons) {
            leftPane.getChildren().addAll(createPrimaryButton("Add"), createPrimaryButton("Remove"));
        }

        Button backBtn = createSecondaryButton("← Back");
        backBtn.setOnAction(e -> primaryStage.setScene(withEditButtons ? homeManagerScene : homeCustomerScene));
        leftPane.getChildren().add(backBtn);

        SplitPane splitPane = new SplitPane(leftPane, new VBox());
        splitPane.setDividerPositions(0.5);

        return new Scene(splitPane, 600, 400);
    }

    private Button createPrimaryButton(String text) {
        Button btn = new Button(text);
        btn.setPrefSize(200, 45);
        btn.setStyle(
                "-fx-background-color: #1976d2;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 15px;" +
                "-fx-background-radius: 10;"
        );
        return btn;
    }
    
    private Button createSecondaryButton(String text) {
        Button btn = new Button(text);
        btn.setPrefSize(200, 40);
        btn.setStyle(
                "-fx-background-color: #eeeeee;" +
                "-fx-font-size: 14px;" +
                "-fx-background-radius: 10;"
        );
        return btn;
    }

    public static void main(String[] args) {
        launch(args);
    }


}
