module teamscheduler.ui {
    requires teamscheduler.domain;
    requires teamscheduler.persistence;
    requires javafx.controls;
    requires javafx.fxml;
    requires java.net.http;
  requires com.fasterxml.jackson.datatype.jsr310;

    exports teamscheduler.ui.application;
    exports teamscheduler.ui.controllers;

    opens teamscheduler.ui.controllers to javafx.fxml;
    opens teamscheduler.ui.api to javafx.fxml; // Opens EventAPIClient for JavaFX reflection (if needed)
}
