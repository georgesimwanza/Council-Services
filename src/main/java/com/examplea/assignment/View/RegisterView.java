package com.examplea.assignment.View;

import com.examplea.assignment.Database.LocalDatabase;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class RegisterView {
    private VBox root;
    private LocalDatabase db;

    public RegisterView() {
        db = new LocalDatabase();
        initializeUI();
    }

    private void initializeUI() {
        // Create the main container
        root = new VBox(20);
        root.setPadding(new Insets(40, 50, 40, 50));
        root.setAlignment(Pos.CENTER);
        root.setPrefWidth(400);
        root.setMaxWidth(400);
        root.getStyleClass().add("vbox");

        // Title with two lines
        VBox titleBox = new VBox(5);
        titleBox.setAlignment(Pos.CENTER);

        Label mainTitle = new Label("Register Form");
        mainTitle.setId("title-label");

        Label subTitle = new Label("Create Account");
        subTitle.getStyleClass().add("signup-label");
        subTitle.setStyle("-fx-font-size: 18px; -fx-font-weight: 500;");

        titleBox.getChildren().addAll(mainTitle, subTitle);

        // Form fields
        TextField emailField = new TextField();
        emailField.setPromptText("Email or Phone");
        emailField.getStyleClass().add("text-field");
        VBox.setVgrow(emailField, Priority.NEVER);

        TextField firstnameField = new TextField();
        firstnameField.setPromptText("Firstname");
        firstnameField.getStyleClass().add("text-field");
        VBox.setVgrow(firstnameField, Priority.NEVER);

        TextField lastnameField = new TextField();
        lastnameField.setPromptText("Lastname");
        lastnameField.getStyleClass().add("text-field");
        VBox.setVgrow(lastnameField, Priority.NEVER);

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        passwordField.getStyleClass().add("password-field");
        VBox.setVgrow(passwordField, Priority.NEVER);

        // Register button
        Button registerButton = new Button("REGISTER");
        registerButton.getStyleClass().add("button");
        registerButton.setMaxWidth(Double.MAX_VALUE);
        VBox.setVgrow(registerButton, Priority.NEVER);

        // Login section
        HBox loginBox = new HBox(5);
        loginBox.setAlignment(Pos.CENTER);

        Label loginLabel = new Label("Already have an account?");
        loginLabel.getStyleClass().add("signup-label");

        Hyperlink loginLink = new Hyperlink("Login now");
        loginLink.getStyleClass().add("signup-hyperlink");

        loginBox.getChildren().addAll(loginLabel, loginLink);

        // Add all elements to the main container
        root.getChildren().addAll(
                titleBox,
                emailField,
                firstnameField,
                lastnameField,
                passwordField,
                registerButton,
                loginBox
        );

        // 🔗 Handle navigation to Login view
        loginLink.setOnAction(e -> {
            if (onNavigateToLogin != null) {
                onNavigateToLogin.run();
            }
        });

        // 🚀 Handle registration with local SQLite database
        registerButton.setOnAction(e -> {
            String email = emailField.getText().trim();
            String firstName = firstnameField.getText().trim();
            String lastName = lastnameField.getText().trim();
            String password = passwordField.getText();

            // Validate inputs
            if (email.isEmpty() || firstName.isEmpty() || lastName.isEmpty() || password.isEmpty()) {
                showAlert(Alert.AlertType.WARNING, "Validation Error", "Please fill in all fields");
                return;
            }

            // Validate email format
            if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
                showAlert(Alert.AlertType.WARNING, "Validation Error", "Please enter a valid email address");
                return;
            }

            // Validate password length
            if (password.length() < 6) {
                showAlert(Alert.AlertType.WARNING, "Validation Error", "Password must be at least 6 characters");
                return;
            }

            // Check if user already exists
            if (db.userExists(email)) {
                showAlert(Alert.AlertType.ERROR, "Registration Failed", "An account with this email already exists!");
                return;
            }

            // Register user in local database
            if (db.registerUser(firstName, lastName, email, password)) {
                showAlert(Alert.AlertType.INFORMATION, "Success", "Registration successful! You can now login.");

                // Clear fields
                emailField.clear();
                firstnameField.clear();
                lastnameField.clear();
                passwordField.clear();

                // Trigger success callback
                if (onRegisterSuccess != null) {
                    onRegisterSuccess.run();
                }
            } else {
                showAlert(Alert.AlertType.ERROR, "Registration Failed", "An error occurred during registration. Please try again.");
            }
        });
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public Parent getRoot() {
        return root;
    }

    // Navigation callbacks
    private Runnable onNavigateToLogin;
    private Runnable onRegisterSuccess;

    public void setOnNavigateToLogin(Runnable onNavigateToLogin) {
        this.onNavigateToLogin = onNavigateToLogin;
    }

    public void setOnRegisterSuccess(Runnable onRegisterSuccess) {
        this.onRegisterSuccess = onRegisterSuccess;
    }
}