module teamscheduler.ui {
    requires teamscheduler.domain;
    requires teamscheduler.persistence;
    requires teamscheduler.restapi;

    requires javafx.controls;
    requires javafx.fxml;

    exports teamscheduler.ui.application;
    exports teamscheduler.ui.controllers;

    opens teamscheduler.ui.controllers to javafx.fxml; // For FXML injection in controllers
}

