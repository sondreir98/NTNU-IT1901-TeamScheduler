package org.teamscheduler.ui;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class SecondaryController {

    @FXML
    private void switchToPrimary() throws IOException {
        TeamSchedulerApp.setRoot("primary");
    }

     @FXML
    private TextField eventNameField;

    @FXML
    private void initialize() {
        // Initialization logic
    }

    @FXML
    private void handleCreateEvent() {
        // Logic to create a new calendar event
    }
}