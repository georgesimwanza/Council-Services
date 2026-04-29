package com.examplea.assignment;

import com.examplea.assignment.View.*;
import javafx.application.Application;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Launcher extends Application {

    private Stage primaryStage;
    private Scene scene;
    private VBox sceneRoot;

    @Override
    public void start(Stage primaryStage) throws Exception {
        this.primaryStage = primaryStage;

       //MAIN SCENE
        sceneRoot = new VBox();
        sceneRoot.setAlignment(javafx.geometry.Pos.CENTER);
        sceneRoot.setStyle("-fx-background-color: linear-gradient(to bottom right, #6a11cb, #2575fc);");

        scene = new Scene(sceneRoot, 800, 600);

        //FIRST PAGE
     showMainView();

        primaryStage.setTitle("Community Portal");
        primaryStage.setScene(scene);
        primaryStage.setMinWidth(400);
        primaryStage.setMinHeight(500);
        primaryStage.show();
    }

    private void showLoginView() {
        loginView loginView = new loginView();

       //NAVIGATIONS
        loginView.setOnNavigateToRegister(() -> showRegisterView());
        loginView.setOnLoginSuccess(() -> showMainView());

        //SET THE VIEW IN THE SCENE
        sceneRoot.getChildren().clear();
        sceneRoot.getChildren().add(loginView.getRoot());

       //LOAD CSS
        loadCSS("/com/examplea/assignment/View/loginView.css");

        primaryStage.setTitle("Login - Community Portal");
    }

    private void showRegisterView() {
        RegisterView registerView = new RegisterView();

     //NAVIGATIONS
        registerView.setOnNavigateToLogin(() -> showLoginView());
        registerView.setOnRegisterSuccess(() -> showMainView());

      //SET THE VIEW IN THE SCENE
        sceneRoot.getChildren().clear();
        sceneRoot.getChildren().add(registerView.getRoot());

        // Load CSS
        loadCSS("/com/examplea/assignment/View/register.css");

        primaryStage.setTitle("Register - Community Portal");
    }
    private void showProblemView() {
        ProblemView problemView = new ProblemView();



        //SET THE VIEW IN THE SCENE
        sceneRoot.getChildren().clear();
        sceneRoot.getChildren().add(problemView.getRoot());

        //LOAD CSS
        loadCSS("/com/examplea/assignment/View/ProblemView.css");

        primaryStage.setTitle("Report Problem- Community Portal");
    }
    private void showPermitView() {
        PermitView permitView = new PermitView();
        sceneRoot.getChildren().clear();
        sceneRoot.getChildren().add(permitView.getRoot());
        loadCSS("/com/examplea/assignment/View/ProblemView.css");
        primaryStage.setTitle("apply for a permit- Community Portal");
    }
    private void showPaymentView() {
       PaymentView paymentView = new PaymentView();
        sceneRoot.getChildren().clear();
        sceneRoot.getChildren().add(paymentView.getRoot());
        loadCSS("/com/examplea/assignment/View/ProblemView.css");
        primaryStage.setTitle("apply for a permit- Community Portal");
    }
    private void showAppointmentView() {
        AppointmentView appointmentView = new AppointmentView();
        sceneRoot.getChildren().clear();
        sceneRoot.getChildren().add(appointmentView.getRoot());
        loadCSS("/com/examplea/assignment/View/ProblemView.css");
        primaryStage.setTitle("apply for a permit- Community Portal");
    }
    private void showPropertyManagementView() {
        PropertyManagementView propertyManagementView = new PropertyManagementView();
        sceneRoot.getChildren().clear();
        sceneRoot.getChildren().add(propertyManagementView.getRoot());
        loadCSS("/com/examplea/assignment/View/ProblemView.css");
        primaryStage.setTitle("apply for a permit- Community Portal");
    }


    private void showMainView() {
        mainView mainView = new mainView();

        //NAVIGATION
        sceneRoot.getChildren().clear();
        sceneRoot.getChildren().add(mainView.getRoot());
        mainView.setOnPaymentClick(() -> showPaymentView());
        mainView.setOnPermitClick(() -> showPermitView());
        mainView.setOnReportClick(() -> showProblemView());
        mainView.setOnAppointmentClick(() -> showAppointmentView());
        mainView.setOnPropertyManagementClick(() -> showPropertyManagementView());

        // Load CSS
        loadCSS("/com/examplea/assignment/View/main-view.css");

        primaryStage.setTitle("Community Portal");


        primaryStage.setWidth(1200);
        primaryStage.setHeight(800);
    }

    private void loadCSS(String cssPath) {
        try {
            scene.getStylesheets().clear();
            String cssUrl = getClass().getResource(cssPath).toExternalForm();
            System.out.println("Loading CSS: " + cssUrl);
            scene.getStylesheets().add(cssUrl);
        } catch (Exception e) {
            System.err.println("Failed to load CSS: " + cssPath);
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}