package com.examplea.assignment.View;

import com.examplea.assignment.Database.LocalDatabase;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class ProblemView {
    private VBox root;
    private LocalDatabase db;

    // Navigation callbacks
    private Runnable onNavigateToLogin;
    private Runnable onRegisterSuccess;

    public ProblemView() {
        db = new LocalDatabase();
        initializeUI();
    }

    private void initializeUI() {
        // Create the main container
        root = new VBox(20);
        root.setPadding(new Insets(40, 50, 40, 50));
        root.setAlignment(Pos.CENTER);
        root.setPrefWidth(700);
        root.setMaxWidth(700);
        root.setPrefHeight(600);
        root.setMinHeight(600);
        root.getStyleClass().add("vbox");

        // Title with two lines
        VBox titleBox = new VBox(5);
        titleBox.setAlignment(Pos.CENTER);

        Label mainTitle = new Label("Report Problem");
        mainTitle.setId("title-label");

        Label subTitle = new Label("Report a Problem");
        subTitle.getStyleClass().add("signup-label");
        subTitle.setStyle("-fx-font-size: 18px; -fx-font-weight: 500;");

        titleBox.getChildren().addAll(mainTitle, subTitle);

        // Form fields
        TextField emailField = new TextField();
        emailField.setPromptText("Email");
        emailField.getStyleClass().add("text-field");
        VBox.setVgrow(emailField, Priority.NEVER);

        TextArea problemDescription = new TextArea();
        problemDescription.setPromptText("Problem Description");
        problemDescription.getStyleClass().add("problem-field");
        problemDescription.setWrapText(true);
        VBox.setVgrow(problemDescription, Priority.NEVER);

        // Submit button
        Button submitButton = new Button("SUBMIT");
        submitButton.getStyleClass().add("button");
        submitButton.setMaxWidth(Double.MAX_VALUE);
        VBox.setVgrow(submitButton, Priority.NEVER);


        root.getChildren().addAll(
                titleBox,
                emailField,
                problemDescription,
                submitButton
        );


        submitButton.setOnAction(e -> {
            String email = emailField.getText().trim();
            String problem = problemDescription.getText().trim();

            if (email.isEmpty() || problem.isEmpty()) {
                showAlert(Alert.AlertType.WARNING, "Please fill in all fields");
                return;
            }

            if (db.registerProblem(email, problem)) {
                showAlert(Alert.AlertType.INFORMATION, "Problem reported successfully!");
                if (onRegisterSuccess != null) onRegisterSuccess.run();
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

    public Parent getRoot() {
        return root;
    }



}
