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

public class AppointmentView {
    private VBox root;
    private LocalDatabase db;
    private File selectedFile; // Optional supporting document

    public AppointmentView() {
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

        Label mainTitle = new Label("Book an Appointment");
        mainTitle.setId("title-label");

        Label subTitle = new Label("Fill in the details below to schedule an appointment.");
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

        // Appointment Type
        ComboBox<String> appointmentTypeCombo = new ComboBox<>();
        appointmentTypeCombo.getItems().addAll(
                "Meeting",
                "Consultation",
                "Permit Inquiry",
                "Other"
        );
        appointmentTypeCombo.setPromptText("Select Appointment Type");
        appointmentTypeCombo.getStyleClass().add("combo-box");

        // Preferred Date & Time
        DatePicker datePicker = new DatePicker();
        datePicker.setPromptText("Preferred Date");

        TextField timeField = new TextField();
        timeField.setPromptText("Preferred Time (HH:MM)");
        timeField.getStyleClass().add("text-field");

        // Notes
        TextArea notesArea = new TextArea();
        notesArea.setPromptText("Additional Notes (optional)");
        notesArea.getStyleClass().add("problem-field");
        notesArea.setWrapText(true);
        VBox.setVgrow(notesArea, Priority.NEVER);

        // Upload Supporting Document
        Label fileLabel = new Label("No file selected");
        fileLabel.setStyle("-fx-font-size: 13px; -fx-text-fill: gray;");

        Button uploadButton = new Button("Upload Supporting Document");
        uploadButton.getStyleClass().add("button-upload");

        uploadButton.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Select Supporting Document");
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
        Button submitButton = new Button("BOOK APPOINTMENT");
        submitButton.getStyleClass().add("button");
        submitButton.setMaxWidth(Double.MAX_VALUE);

        // Add everything to main container
        root.getChildren().addAll(
                titleBox,
                fullNameField,
                emailField,
                phoneField,
                appointmentTypeCombo,
                datePicker,
                timeField,
                notesArea,
                uploadBox,
                submitButton
        );

        // Handle submission
        submitButton.setOnAction(e -> {
            String fullName = fullNameField.getText().trim();
            String email = emailField.getText().trim();
            String phone = phoneField.getText().trim();
            String appointmentType = appointmentTypeCombo.getValue();
            String date = (datePicker.getValue() != null) ? datePicker.getValue().toString() : "";
            String time = timeField.getText().trim();
            String notes = notesArea.getText().trim();

            if (fullName.isEmpty() || email.isEmpty() || phone.isEmpty() || appointmentType == null || date.isEmpty() || time.isEmpty()) {
                showAlert(Alert.AlertType.WARNING, "Please fill in all required fields.");
                return;
            }

            // Save to database (for now, use registerProblem as placeholder)
            String record = appointmentType + " on " + date + " at " + time + " - " + notes;
            if (db.registerProblem(email, record)) {
                showAlert(Alert.AlertType.INFORMATION, "Appointment booked successfully!");
                fullNameField.clear();
                emailField.clear();
                phoneField.clear();
                appointmentTypeCombo.setValue(null);
                datePicker.setValue(null);
                timeField.clear();
                notesArea.clear();
                fileLabel.setText("No file selected");
                selectedFile = null;
            } else {
                showAlert(Alert.AlertType.ERROR, "An error occurred while booking your appointment. Please try again.");
            }
        });
    }

    private void showAlert(Alert.AlertType type, String message) {
        Alert alert = new Alert(type);
        alert.setTitle("Appointment Booking");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    // Required to attach this view in your Launcher
    public Parent getRoot() {
        return root;
    }
}
