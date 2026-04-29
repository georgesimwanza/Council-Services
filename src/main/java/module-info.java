module com.examplea.assignment {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;
    requires javafx.graphics;
    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires com.almasb.fxgl.all;
    requires java.desktop;
    requires jakarta.persistence;
    requires spring.data.jpa;
    requires spring.web;
    requires spring.context;
    requires spring.data.commons;
    requires spring.beans;
    requires java.net.http;
    requires static lombok;

    opens com.examplea.assignment to javafx.fxml;
    exports com.examplea.assignment;
    exports com.examplea.assignment.View to javafx.graphics;
    exports com.examplea.assignment.Controllers;
    opens com.examplea.assignment.Controllers to javafx.fxml;
}