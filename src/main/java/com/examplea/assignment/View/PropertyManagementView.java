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

public class PropertyManagementView {
    private VBox root;
    private LocalDatabase db;
    private File selectedFile; // Optional property document

    public PropertyManagementView() {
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

        Label mainTitle = new Label("Property Management");
        mainTitle.setId("title-label");

        Label subTitle = new Label("Enter property details below.");
        subTitle.getStyleClass().add("signup-label");
        subTitle.setStyle("-fx-font-size: 16px; -fx-font-weight: 500;");

        titleBox.getChildren().addAll(mainTitle, subTitle);

        // Fields
        TextField ownerNameField = new TextField();
        ownerNameField.setPromptText("Property Owner Name");
        ownerNameField.getStyleClass().add("text-field");

        TextField propertyIdField = new TextField();
        propertyIdField.setPromptText("Property ID");
        propertyIdField.getStyleClass().add("text-field");

        ComboBox<String> propertyTypeCombo = new ComboBox<>();
        propertyTypeCombo.getItems().addAll(
                "Residential",
                "Commercial",
                "Industrial",
                "Land"
        );
        propertyTypeCombo.setPromptText("Select Property Type");
        propertyTypeCombo.getStyleClass().add("combo-box");

        TextField addressField = new TextField();
        addressField.setPromptText("Property Address");
        addressField.getStyleClass().add("text-field");

        ComboBox<String> statusCombo = new ComboBox<>();
        statusCombo.getItems().addAll(
                "Available",
                "Occupied",
                "Under Maintenance"
        );
        statusCombo.setPromptText("Property Status");
        statusCombo.getStyleClass().add("combo-box");

        TextArea notesArea = new TextArea();
        notesArea.setPromptText("Additional Notes (optional)");
        notesArea.getStyleClass().add("problem-field");
        notesArea.setWrapText(true);
        VBox.setVgrow(notesArea, Priority.NEVER);

        // Upload Property Document
        Label fileLabel = new Label("No file selected");
        fileLabel.setStyle("-fx-font-size: 13px; -fx-text-fill: gray;");

        Button uploadButton = new Button("Upload Property Document");
        uploadButton.getStyleClass().add("button-upload");

        uploadButton.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Select Property Document");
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
        Button submitButton = new Button("SAVE PROPERTY");
        submitButton.getStyleClass().add("button");
        submitButton.setMaxWidth(Double.MAX_VALUE);

        // Add everything to root
        root.getChildren().addAll(
                titleBox,
                ownerNameField,
                propertyIdField,
                propertyTypeCombo,
                addressField,
                statusCombo,
                notesArea,
                uploadBox,
                submitButton
        );

        // Handle submission
        submitButton.setOnAction(e -> {
            String ownerName = ownerNameField.getText().trim();
            String propertyId = propertyIdField.getText().trim();
            String propertyType = propertyTypeCombo.getValue();
            String address = addressField.getText().trim();
            String status = statusCombo.getValue();
            String notes = notesArea.getText().trim();

            if (ownerName.isEmpty() || propertyId.isEmpty() || propertyType == null || address.isEmpty() || status == null) {
                showAlert(Alert.AlertType.WARNING, "Please fill in all required fields.");
                return;
            }

            String record = propertyType + " | " + status + " | " + address + " | Notes: " + notes;
            if (db.registerProblem(ownerName, record)) { // Using registerProblem as placeholder
                showAlert(Alert.AlertType.INFORMATION, "Property record saved successfully!");
                ownerNameField.clear();
                propertyIdField.clear();
                propertyTypeCombo.setValue(null);
                addressField.clear();
                statusCombo.setValue(null);
                notesArea.clear();
                fileLabel.setText("No file selected");
                selectedFile = null;
            } else {
                showAlert(Alert.AlertType.ERROR, "Failed to save property record. Please try again.");
            }
        });
    }

    private void showAlert(Alert.AlertType type, String message) {
        Alert alert = new Alert(type);
        alert.setTitle("Property Management");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    // Required to attach this view in your Launcher
    public Parent getRoot() {
        return root;
    }
}
