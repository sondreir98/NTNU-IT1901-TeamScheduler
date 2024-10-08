module org.teamscheduler.ui {
    requires transitive org.teamscheduler.core;
    requires transitive javafx.graphics;
    requires javafx.controls;
    requires javafx.fxml;

    opens org.teamscheduler.ui to javafx.fxml;
    exports org.teamscheduler.ui;
}
