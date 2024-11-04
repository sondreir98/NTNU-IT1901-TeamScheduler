package teamscheduler.ui.controllers;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import teamscheduler.ui.application.TeamSchedulerApp;

public class AboutController {

    @FXML
    public void switchToPrimary() throws IOException {
        TeamSchedulerApp.setRoot("ui/TeamScheduler");
    }

     @FXML
    public TextField eventNameField;


    public void setEventNameField(TextField eventNameField) {
        this.eventNameField = eventNameField;
    }

}


