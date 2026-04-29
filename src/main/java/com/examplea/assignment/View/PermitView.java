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

public class PermitView {
    private VBox root;
    private LocalDatabase db;
    private File selectedFile; // To hold uploaded NRC file

    public PermitView() {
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
        root.setPrefHeight(650);
        root.setMinHeight(650);
        root.getStyleClass().add("vbox");

        // Title
        VBox titleBox = new VBox(5);
        titleBox.setAlignment(Pos.CENTER);

        Label mainTitle = new Label("Apply for a Permit");
        mainTitle.setId("title-label");

        Label subTitle = new Label("Please fill out the form below to report your issue.");
        subTitle.getStyleClass().add("signup-label");
        subTitle.setStyle("-fx-font-size: 16px; -fx-font-weight: 500;");

        titleBox.getChildren().addAll(mainTitle, subTitle);

        // Fields
        TextField fullNameField = new TextField();
        fullNameField.setPromptText("Full Name");
        fullNameField.getStyleClass().add("text-field");

        TextField nrcField = new TextField();
        nrcField.setPromptText("NRC Number (e.g., 123456/78/9)");
        nrcField.getStyleClass().add("text-field");

        TextField phoneField = new TextField();
        phoneField.setPromptText("Phone Number");
        phoneField.getStyleClass().add("text-field");

        TextField emailField = new TextField();
        emailField.setPromptText("Email Address");
        emailField.getStyleClass().add("text-field");

        TextArea problemDescription = new TextArea();
        problemDescription.setPromptText("Describe the reason for the Permit");
        problemDescription.getStyleClass().add("problem-field");
        problemDescription.setWrapText(true);
        VBox.setVgrow(problemDescription, Priority.NEVER);

        // NRC upload button
        Label fileLabel = new Label("No file selected");
        fileLabel.setStyle("-fx-font-size: 13px; -fx-text-fill: gray;");

        Button uploadButton = new Button("Upload Permit File");
        uploadButton.getStyleClass().add("button-upload");

        uploadButton.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Select Permit Request File");
            fileChooser.getExtensionFilters().addAll(
                    new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg", "*.pdf")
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
        Button submitButton = new Button("SUBMIT");
        submitButton.getStyleClass().add("button");
        submitButton.setMaxWidth(Double.MAX_VALUE);

        // Add everything to main container
        root.getChildren().addAll(
                titleBox,
                fullNameField,
                nrcField,
                phoneField,
                emailField,
                problemDescription,
                uploadBox,
                submitButton
        );

        // Handle submission
        submitButton.setOnAction(e -> {
            String fullName = fullNameField.getText().trim();
            String nrc = nrcField.getText().trim();
            String phone = phoneField.getText().trim();
            String email = emailField.getText().trim();
            String problem = problemDescription.getText().trim();

            if (fullName.isEmpty() || nrc.isEmpty() || phone.isEmpty() || email.isEmpty() || problem.isEmpty()) {
                showAlert(Alert.AlertType.WARNING, "Please fill in all fields.");
                return;
            }

            if (selectedFile == null) {
                showAlert(Alert.AlertType.WARNING, "Please upload your permit request file before submitting.");
                return;
            }

            if (db.registerProblem(email, problem)) {
                showAlert(Alert.AlertType.INFORMATION, "Permit application successfully!");
                fullNameField.clear();
                nrcField.clear();
                phoneField.clear();
                emailField.clear();
                problemDescription.clear();
                fileLabel.setText("No file selected");
                selectedFile = null;
            } else {
                showAlert(Alert.AlertType.ERROR, "An error occurred while reporting the problem. Please try again.");
            }
        });
    }

    private void showAlert(Alert.AlertType type, String message) {
        Alert alert = new Alert(type);
        alert.setTitle("Problem Report");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    // ✅ FIX: Add this method
    public Parent getRoot() {
        return root;
    }
}
