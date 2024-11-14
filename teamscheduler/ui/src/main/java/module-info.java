module teamscheduler.ui {
    requires teamscheduler.domain;
    requires teamscheduler.persistence;
    requires teamscheduler.restapi;

    requires javafx.controls;
    requires javafx.fxml;

    exports org.jesobi.teamscheduler.ui.application;
    exports org.jesobi.teamscheduler.ui.controllers;

    opens org.jesobi.teamscheduler.ui.controllers to javafx.fxml; // For FXML injection in controllers
}

