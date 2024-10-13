module teamscheduler.ui {
    requires teamscheduler.core;
    requires teamscheduler.persistence;
    requires javafx.controls;
    requires javafx.fxml;

    opens ui.controllers to javafx.graphics, javafx.fxml;
    // exports ui.application;?
}
