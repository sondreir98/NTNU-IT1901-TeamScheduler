module org.teamscheduler.ui {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.teamscheduler.core;

    opens org.teamscheduler to javafx.fxml;
    exports org.teamscheduler.ui;
}
