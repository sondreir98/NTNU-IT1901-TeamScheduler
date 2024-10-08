module org.teamscheduler.ui {
    requires javafx.controls;
    requires javafx.graphics;
    requires javafx.fxml;
    requires org.teamscheduler.core;

    opens org.teamscheduler.ui to javafx.fxml;
    exports org.teamscheduler.ui;
}
