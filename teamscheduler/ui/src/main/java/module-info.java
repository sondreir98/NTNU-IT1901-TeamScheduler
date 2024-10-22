module teamscheduler.ui {
    requires teamscheduler.core;
    requires teamscheduler.persistence;
    requires javafx.controls;
    requires javafx.fxml;

    exports ui.application;
    exports ui.controllers;

    opens ui.controllers to
            javafx.graphics,
            javafx.fxml;
}
