package org.jesobi.teamscheduler.ui.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import org.jesobi.teamscheduler.ui.application.TeamSchedulerApp;

import java.io.IOException;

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


