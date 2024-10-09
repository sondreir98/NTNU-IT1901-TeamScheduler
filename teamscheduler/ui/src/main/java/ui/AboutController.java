//teamscheduler/ui/src/main/java/ui/AboutController.java
package ui;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class AboutController {

    @FXML
    private void switchToPrimary() throws IOException {
        TeamSchedulerApp.setRoot("TeamScheduler");
    }

     @FXML
    private TextField eventNameField;

}