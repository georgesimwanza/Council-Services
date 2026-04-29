package com.examplea.assignment.View;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;

public class mainView {
    private BorderPane root;
    private HBox menuContainer;
    private TextField searchField;

    // CARD EFFECTS
    private static final DropShadow CARD_SHADOW = new DropShadow(15, 0, 4, Color.rgb(0, 0, 0, 0.15));
    private static final DropShadow CARD_HOVER_SHADOW = new DropShadow(30, 0, 8, Color.rgb(0, 0, 0, 0.3));

    // Navigation callbacks
    private Runnable onPaymentClick;
    private Runnable onPermitClick;
    private Runnable onReportClick;
    private Runnable onPropertyClick;
    private Runnable onAppointmentClick;
    private Runnable onSettingsClick;
    private Runnable onPropertyManagementClick;

    public mainView() {
        initializeUI();
    }

    // Setter methods for callbacks
    public void setOnPaymentClick(Runnable r) { this.onPaymentClick = r; }
    public void setOnPermitClick(Runnable r) { this.onPermitClick = r; }
    public void setOnReportClick(Runnable r) { this.onReportClick = r; }
    public void setOnPropertyClick(Runnable r) { this.onPropertyClick = r; }
    public void setOnAppointmentClick(Runnable r) { this.onAppointmentClick = r; }
    public void setOnSettingsClick(Runnable r) { this.onSettingsClick = r; }
    public void setOnPropertyManagementClick(Runnable r) { this.onPropertyManagementClick = r; }
    private void initializeUI() {
        root = new BorderPane();
        root.getStyleClass().add("root");

        VBox mainContent = new VBox();
        mainContent.setAlignment(Pos.TOP_CENTER);

        VBox header = createHeader();
        VBox menu = createMenu();
        VBox recentActivity = createRecentActivity();

        mainContent.getChildren().addAll(header, menu, recentActivity);

        ScrollPane scrollPane = new ScrollPane(mainContent);
        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

        root.setCenter(scrollPane);
    }

    private VBox createHeader() {
        VBox header = new VBox();
        header.getStyleClass().add("header");
        header.setAlignment(Pos.CENTER);
        header.setPadding(new Insets(60, 20, 20, 20));
        header.setSpacing(10);

        Label welcomeLine1 = new Label("Welcome to the Community");
        welcomeLine1.getStyleClass().add("welcome-text");

        Label subtitle = new Label("Access all your local services in one convenient place");
        subtitle.getStyleClass().add("subtitle-text");

        HBox searchContainer = createSearchBar();

        header.getChildren().addAll(welcomeLine1, subtitle, searchContainer);
        return header;
    }

    private HBox createSearchBar() {
        HBox searchContainer = new HBox();
        searchContainer.setAlignment(Pos.CENTER);
        searchContainer.setPadding(new Insets(20, 0, 20, 0));
        searchContainer.setMaxWidth(600);

        searchField = new TextField();
        searchField.setPromptText("🔍 Search for services...");
        searchField.getStyleClass().add("search-field");
        searchField.setPrefHeight(50);
        searchField.setMaxWidth(600);
        HBox.setHgrow(searchField, Priority.ALWAYS);

        searchContainer.getChildren().add(searchField);
        return searchContainer;
    }

    private VBox createMenu() {
        VBox wrapper = new VBox();
        wrapper.setAlignment(Pos.CENTER);
        wrapper.setSpacing(30);
        wrapper.setPadding(new Insets(20, 40, 20, 40));

        menuContainer = new HBox(25);
        menuContainer.setAlignment(Pos.CENTER);
        menuContainer.getStyleClass().add("menu-container");

        // FIRST ROW CARDS
        VBox taxCard = createCard("Make Tax Payment", "Pay your taxes online securely", "tax", "#8B5CF6", () -> {
            if (onPaymentClick != null) onPaymentClick.run();
        });
        VBox businessCard = createCard("Apply for a Permit", "Submit permit applications easily", "business", "#3B82F6", () -> {
            if (onPermitClick != null) onPermitClick.run();
        });
        VBox reportCard = createCard("Report Local Issue", "Help improve your community", "report", "#F97316", () -> {
            if (onReportClick != null) onReportClick.run();
        });

        HBox secondRow = new HBox(25);
        secondRow.setAlignment(Pos.CENTER);

        // SECOND ROW CARDS
        VBox propertyCard = createCard("Property Services", "Manage property records", "property", "#10B981", () -> {
            if (onPropertyManagementClick != null) onPropertyManagementClick.run();
        });
        VBox appointmentCard = createCard("Book Appointment", "Schedule office visits", "appointment", "#6366F1", () -> {
            if (onAppointmentClick != null) onAppointmentClick.run();
        });
        VBox settingsCard = createCard("Account Settings", "Manage your profile", "settings", "#6B7280", () -> {
            if (onSettingsClick != null) onSettingsClick.run();
        });

        menuContainer.getChildren().addAll(taxCard, businessCard, reportCard);
        secondRow.getChildren().addAll(propertyCard, appointmentCard, settingsCard);

        wrapper.getChildren().addAll(menuContainer, secondRow);
        return wrapper;
    }

    private VBox createCard(String title, String description, String iconType, String color, Runnable onClick) {
        VBox card = new VBox();
        card.setAlignment(Pos.TOP_LEFT);
        card.setSpacing(15);
        card.setPadding(new Insets(25, 20, 25, 20));
        card.getStyleClass().add("card");
        card.setEffect(CARD_SHADOW);

        StackPane iconContainer = createIcon(iconType, color);

        Label titleLabel = new Label(title);
        titleLabel.getStyleClass().add("card-title");
        titleLabel.setWrapText(true);

        Label descLabel = new Label(description);
        descLabel.getStyleClass().add("card-description");
        descLabel.setWrapText(true);

        HBox arrowBox = new HBox(5);
        arrowBox.setAlignment(Pos.CENTER_LEFT);
        Label getStarted = new Label("Get Started");
        getStarted.getStyleClass().add("get-started-text");
        Label arrow = new Label("→");
        arrow.getStyleClass().add("arrow-icon");
        arrowBox.getChildren().addAll(getStarted, arrow);
        arrowBox.getStyleClass().add("arrow-container");

        // HOVER EFFECT
        card.setOnMouseEntered(e -> card.setEffect(CARD_HOVER_SHADOW));
        card.setOnMouseExited(e -> card.setEffect(CARD_SHADOW));

        // CLICK HANDLER
        card.setOnMouseClicked(e -> {
            if (onClick != null) onClick.run();
        });

        card.getChildren().addAll(iconContainer, titleLabel, descLabel, arrowBox);
        return card;
    }

    private StackPane createIcon(String iconType, String color) {
        StackPane iconContainer = new StackPane();
        iconContainer.getStyleClass().add("icon-container");
        iconContainer.setPrefSize(60, 60);

        Circle background = new Circle(30);
        background.getStyleClass().add("icon-background");
        background.setFill(Color.web(color + "33"));

        javafx.scene.Node iconContent = createIconContent(iconType, color);
        iconContainer.getChildren().addAll(background, iconContent);
        return iconContainer;
    }

    private javafx.scene.Node createIconContent(String iconType, String color) {
        switch (iconType.toLowerCase()) {
            case "tax": return createTaxIcon(color);
            case "business": return createBusinessIcon(color);
            case "report": return createReportIcon(color);
            case "property": return createPropertyIcon(color);
            case "appointment": return createAppointmentIcon(color);
            case "settings": return createSettingsIcon(color);
            default: return createDefaultIcon(color);
        }
    }

    // ICONS
    private javafx.scene.Node createTaxIcon(String color) {
        Label dollarSign = new Label("$");
        dollarSign.setStyle("-fx-text-fill: " + color + "; -fx-font-size: 28px; -fx-font-weight: bold;");
        return dollarSign;
    }

    private javafx.scene.Node createBusinessIcon(String color) {
        VBox building = new VBox(2);
        building.setAlignment(Pos.CENTER);
        building.getChildren().addAll(
                new Rectangle(18, 4, Color.web(color)),
                new Rectangle(24, 5, Color.web(color)),
                new Rectangle(30, 6, Color.web(color))
        );
        return building;
    }

    private javafx.scene.Node createReportIcon(String color) {
        VBox warning = new VBox(2);
        warning.setAlignment(Pos.CENTER);
        warning.getChildren().addAll(
                new Rectangle(6, 20, Color.web(color)),
                new Circle(3, Color.web(color))
        );
        return warning;
    }

    private javafx.scene.Node createPropertyIcon(String color) {
        VBox house = new VBox(2);
        house.setAlignment(Pos.CENTER);
        house.getChildren().addAll(
                new Rectangle(30, 8, Color.web(color)),
                new Rectangle(25, 18, Color.web(color))
        );
        return house;
    }

    private javafx.scene.Node createAppointmentIcon(String color) {
        VBox calendar = new VBox(3);
        calendar.setAlignment(Pos.CENTER);
        Rectangle header = new Rectangle(28, 6, Color.web(color));
        Rectangle body = new Rectangle(28, 20, Color.TRANSPARENT);
        body.setStroke(Color.web(color));
        body.setStrokeWidth(3);
        calendar.getChildren().addAll(header, body);
        return calendar;
    }

    private javafx.scene.Node createSettingsIcon(String color) {
        StackPane gearIcon = new StackPane();
        gearIcon.getChildren().addAll(
                new Circle(12, Color.TRANSPARENT),
                new Circle(5, Color.web(color))
        );
        return gearIcon;
    }

    private javafx.scene.Node createDefaultIcon(String color) {
        return new Circle(15, Color.web(color));
    }

    private VBox createRecentActivity() {
        VBox activitySection = new VBox(15);
        activitySection.setPadding(new Insets(30, 40, 40, 40));
        activitySection.setAlignment(Pos.CENTER);
        activitySection.setMaxWidth(900);
        activitySection.getStyleClass().add("activity-section");

        Label header = new Label("⏱ Recent Activity");
        header.getStyleClass().add("activity-header");

        activitySection.getChildren().add(header);
        return activitySection;
    }

    public Parent getRoot() {
        return root;
    }
}
