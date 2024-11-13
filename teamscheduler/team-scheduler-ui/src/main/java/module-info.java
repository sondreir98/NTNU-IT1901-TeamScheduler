module teamscheduler.ui {
    requires teamscheduler.domain;
    requires teamscheduler.persistence;
    requires teamscheduler.restapi;

    requires javafx.controls;
    requires javafx.fxml;

    requires java.net.http;
    requires com.fasterxml.jackson.databind;
    requires com.fasterxml.jackson.datatype.jsr310; // Add this for JavaTimeModule support

    exports teamscheduler.ui.application;
    exports teamscheduler.ui.controllers;

    opens teamscheduler.ui.controllers to javafx.fxml; // For FXML injection in controllers
}

