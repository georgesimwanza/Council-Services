package com.examplea.assignment.View;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class loginView {
    private VBox root;

    public loginView() {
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

        Label mainTitle = new Label("Login Form");
        mainTitle.setId("title-label");

        Label subTitle = new Label("Login Form");
        subTitle.getStyleClass().add("signup-label");
        subTitle.setStyle("-fx-font-size: 18px; -fx-font-weight: 500;");

        titleBox.getChildren().addAll(mainTitle, subTitle);

        // Form fields
        TextField emailField = new TextField();
        emailField.setPromptText("Email or Phone");
        emailField.getStyleClass().add("text-field");
        VBox.setVgrow(emailField, Priority.NEVER);

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        passwordField.getStyleClass().add("password-field");
        VBox.setVgrow(passwordField, Priority.NEVER);

        // Forgot password link
        Hyperlink forgotPasswordLink = new Hyperlink("Forgot Password?");
        HBox forgotBox = new HBox();
        forgotBox.setAlignment(Pos.CENTER_RIGHT);
        HBox.setHgrow(forgotBox, Priority.ALWAYS);
        forgotBox.getChildren().add(forgotPasswordLink);

        // Login button
        Button loginButton = new Button("LOGIN");
        loginButton.getStyleClass().add("button");
        loginButton.setMaxWidth(Double.MAX_VALUE);
        VBox.setVgrow(loginButton, Priority.NEVER);

        // Signup section
        HBox signupBox = new HBox(5);
        signupBox.setAlignment(Pos.CENTER);

        Label signupLabel = new Label("Not a member?");
        signupLabel.getStyleClass().add("signup-label");

        Hyperlink signupLink = new Hyperlink("Signup now");
        signupLink.getStyleClass().add("signup-hyperlink");

        signupBox.getChildren().addAll(signupLabel, signupLink);

        // Add all elements to the main container
        root.getChildren().addAll(
                titleBox,
                emailField,
                passwordField,
                forgotBox,
                loginButton,
                signupBox
        );

        // Add event handlers for navigation
        signupLink.setOnAction(e -> {
            // This will be handled by the launcher
            if (onNavigateToRegister != null) {
                onNavigateToRegister.run();
            }
        });

        loginButton.setOnAction(e -> {
            // Handle login logic here, then navigate to main view
            if (onLoginSuccess != null) {
                onLoginSuccess.run();
            }
        });
    }

    public Parent getRoot() {
        return root;
    }

    // Navigation callbacks
    private Runnable onNavigateToRegister;
    private Runnable onLoginSuccess;

    public void setOnNavigateToRegister(Runnable onNavigateToRegister) {
        this.onNavigateToRegister = onNavigateToRegister;
    }

    public void setOnLoginSuccess(Runnable onLoginSuccess) {
        this.onLoginSuccess = onLoginSuccess;
    }
}