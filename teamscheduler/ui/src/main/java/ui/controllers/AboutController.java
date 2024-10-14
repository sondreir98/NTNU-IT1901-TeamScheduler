package ui.controllers;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import ui.application.TeamSchedulerApp;

/**
 * This controller in corrently not in use, but will in the future be used to handle input fields
 * Currently the TeamSchedulerController is the input field controller and the EventController.
 * We want to separate these two functionalities.
 */
public class AboutController {
    //TODO: Make about-controller the input field controller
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


