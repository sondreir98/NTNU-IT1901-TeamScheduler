module org.teamscheduler {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.teamscheduler.core;

    opens org.teamscheduler to javafx.fxml;
    exports org.teamscheduler;
}
