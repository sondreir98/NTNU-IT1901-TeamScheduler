module teamscheduler.ui {
    requires transitive teamscheduler.core;
    requires teamscheduler.persistence;
    requires transitive javafx.controls;
    requires javafx.fxml;

    exports ui.application;
    exports ui.controllers;

    opens ui.controllers to javafx.graphics, javafx.fxml;

}
