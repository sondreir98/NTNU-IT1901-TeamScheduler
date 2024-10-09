//teamscheduler/ui/src/main/java/ui/AboutController.java
package ui.controllers;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import ui.application.TeamSchedulerApp;

public class AboutController {

    @FXML
    private void switchToPrimary() throws IOException {
        TeamSchedulerApp.setRoot("ui/TeamScheduler");
    }

     @FXML
    private TextField eventNameField;

}