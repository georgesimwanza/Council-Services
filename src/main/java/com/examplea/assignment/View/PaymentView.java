package com.examplea.assignment.View;

import com.examplea.assignment.Database.LocalDatabase;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;

import java.io.File;

public class PaymentView {
    private VBox root;
    private LocalDatabase db;
    private File selectedFile; // To hold uploaded payment proof

    public PaymentView() {
        db = new LocalDatabase();
        initializeUI();
    }

    private void initializeUI() {
        // Main container
        root = new VBox(20);
        root.setPadding(new Insets(40, 50, 40, 50));
        root.setAlignment(Pos.CENTER);
        root.setPrefWidth(700);
        root.setMaxWidth(700);
        root.setPrefHeight(700);
        root.setMinHeight(700);
        root.getStyleClass().add("vbox");

        // Title
        VBox titleBox = new VBox(5);
        titleBox.setAlignment(Pos.CENTER);

        Label mainTitle = new Label("Community Payment Portal");
        mainTitle.setId("title-label");

        Label subTitle = new Label("Please fill out the form below to complete your payment.");
        subTitle.getStyleClass().add("signup-label");
        subTitle.setStyle("-fx-font-size: 16px; -fx-font-weight: 500;");

        titleBox.getChildren().addAll(mainTitle, subTitle);

        // Fields
        TextField fullNameField = new TextField();
        fullNameField.setPromptText("Full Name");
        fullNameField.getStyleClass().add("text-field");

        TextField emailField = new TextField();
        emailField.setPromptText("Email Address");
        emailField.getStyleClass().add("text-field");

        TextField phoneField = new TextField();
        phoneField.setPromptText("Phone Number");
        phoneField.getStyleClass().add("text-field");

        // Payment type
        ComboBox<String> paymentTypeCombo = new ComboBox<>();
        paymentTypeCombo.getItems().addAll(
                "Water Bill",
                "Business Levy",
                "Property Tax",
                "Community Service Fee",
                "Other"
        );
        paymentTypeCombo.setPromptText("Select Payment Type");
        paymentTypeCombo.getStyleClass().add("combo-box");

        // Amount
        TextField amountField = new TextField();
        amountField.setPromptText("Amount (ZMW)");
        amountField.getStyleClass().add("text-field");

        // Description
        TextArea paymentDescription = new TextArea();
        paymentDescription.setPromptText("Payment Description or Notes (optional)");
        paymentDescription.getStyleClass().add("problem-field");
        paymentDescription.setWrapText(true);
        VBox.setVgrow(paymentDescription, Priority.NEVER);

        // Upload Payment Proof
        Label fileLabel = new Label("No file selected");
        fileLabel.setStyle("-fx-font-size: 13px; -fx-text-fill: gray;");

        Button uploadButton = new Button("Upload Payment Proof");
        uploadButton.getStyleClass().add("button-upload");

        uploadButton.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Select Payment Proof File");
            fileChooser.getExtensionFilters().addAll(
                    new FileChooser.ExtensionFilter("Image or PDF Files", "*.png", "*.jpg", "*.jpeg", "*.pdf")
            );
            selectedFile = fileChooser.showOpenDialog(null);
            if (selectedFile != null) {
                fileLabel.setText("Selected: " + selectedFile.getName());
            } else {
                fileLabel.setText("No file selected");
            }
        });

        HBox uploadBox = new HBox(10, uploadButton, fileLabel);
        uploadBox.setAlignment(Pos.CENTER_LEFT);

        // Submit button
        Button submitButton = new Button("SUBMIT PAYMENT");
        submitButton.getStyleClass().add("button");
        submitButton.setMaxWidth(Double.MAX_VALUE);

        // Add everything to main container
        root.getChildren().addAll(
                titleBox,
                fullNameField,
                emailField,
                phoneField,
                paymentTypeCombo,
                amountField,
                paymentDescription,
                uploadBox,
                submitButton
        );

        // Handle submission
        submitButton.setOnAction(e -> {
            String fullName = fullNameField.getText().trim();
            String email = emailField.getText().trim();
            String phone = phoneField.getText().trim();
            String paymentType = paymentTypeCombo.getValue();
            String amount = amountField.getText().trim();
            String description = paymentDescription.getText().trim();

            if (fullName.isEmpty() || email.isEmpty() || phone.isEmpty() || paymentType == null || amount.isEmpty()) {
                showAlert(Alert.AlertType.WARNING, "Please fill in all required fields.");
                return;
            }

            if (selectedFile == null) {
                showAlert(Alert.AlertType.WARNING, "Please upload proof of payment before submitting.");
                return;
            }

            // Save the record (you can update registerProblem to handle payments)
            if (db.registerProblem(email, paymentType + " - " + description)) {
                showAlert(Alert.AlertType.INFORMATION, "Payment recorded successfully!");
                fullNameField.clear();
                emailField.clear();
                phoneField.clear();
                paymentTypeCombo.setValue(null);
                amountField.clear();
                paymentDescription.clear();
                fileLabel.setText("No file selected");
                selectedFile = null;
            } else {
                showAlert(Alert.AlertType.ERROR, "An error occurred while processing your payment. Please try again.");
            }
        });
    }

    private void showAlert(Alert.AlertType type, String message) {
        Alert alert = new Alert(type);
        alert.setTitle("Payment Portal");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    // ✅ Required method for displaying this view
    public Parent getRoot() {
        return root;
    }
}
