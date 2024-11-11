module teamscheduler.ui {
    requires teamscheduler.domain;
    requires teamscheduler.persistence;
    requires teamscheduler.data;

    requires javafx.controls;
    requires javafx.fxml;
    requires java.net.http;

    exports teamscheduler.ui.application;
    exports teamscheduler.ui.controllers;

    opens teamscheduler.ui.controllers to javafx.fxml;
}
