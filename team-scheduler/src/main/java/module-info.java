module gr2457.teamscheduler {
    requires javafx.controls;
    requires javafx.fxml;

    opens org.teamscheduler to javafx.fxml;
    exports org.teamscheduler;
}
