package org.jesobi.teamscheduler.ui.application;

import javafx.stage.Stage;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.fail;

public class TeamSchedulerAppTest extends ApplicationTest {

    private TeamSchedulerApp app;

    @Override
    public void start(Stage stage) throws IOException {
        try {
            app = new TeamSchedulerApp();
            app.start(stage);
        } catch (IOException e) {
            e.printStackTrace();
            fail("IOException was thrown");
        }
    }

    @Test
    public void testAppStarts() {
        assertDoesNotThrow(() -> {
            interact(() -> {
                Stage stage = new Stage();
                try {
                    new TeamSchedulerApp().start(stage);
                } catch (IOException e) {
                    fail("IOException was thrown: " + e.getMessage());
                }
            });
        });
    }

    @Test
    public void testSchedulerInitialization() {
        assertNotNull(TeamSchedulerApp.getScheduler(), "SchedulerService should be initialized");
    }

    @Test
public void testSceneInitialization() {
    assertDoesNotThrow(() -> {
        interact(() -> {
            try {
                Stage stage = new Stage();
                app.start(stage); // Start the application
                assertNotNull(stage.getScene(), "Scene should be initialized"); // Verify scene initialization
            } catch (IOException e) {
                fail("IOException occurred during app.start: " + e.getMessage());
            }
        });
    });
}

}
