module teamscheduler.dataaccess {
    requires teamscheduler.domain;
    requires java.net.http;
    requires com.fasterxml.jackson.datatype.jsr310;

    exports teamscheduler.dataaccess;

    opens teamscheduler.ui.api to javafx.fxml; // Opens EventAPIClient for JavaFX reflection (if needed)
}
