module teamscheduler.ui {
    requires teamscheduler.core;
    requires teamscheduler.persistence;
    requires javafx.controls;
    requires javafx.fxml;

    opens ui to javafx.graphics, javafx.fxml;
}
