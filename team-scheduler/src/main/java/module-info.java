module org.teamscheduler {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.fasterxml.jackson.databind; // Add Jackson module
    requires com.fasterxml.jackson.datatype.jsr310;

    opens org.teamscheduler to javafx.fxml, javafx.controls, com.fasterxml.jackson.databind,
            com.fasterxml.jackson.datatype.jsr310.JavaTimeModule; // Open to Jackson for
    // reflection

    exports org.teamscheduler;
}
