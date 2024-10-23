/* (C)2024 */
package ui.controllers;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import ui.application.TeamSchedulerApp;

/**
 * AboutController is responsible for switching to the "about TeamScheduler" view.
 * The view is used to display information about the TeamScheduler application.
 * i.e. how to download events and calendars to use in the application.
 */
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
