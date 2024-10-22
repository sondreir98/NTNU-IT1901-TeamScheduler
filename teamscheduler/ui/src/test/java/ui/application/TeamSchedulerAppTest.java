/* (C)2024 */
package ui.application;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.IOException;
import javafx.stage.Stage;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;

public class TeamSchedulerAppTest extends ApplicationTest {

    @Override
    public void start(Stage stage) throws IOException {
        try {
            new TeamSchedulerApp().start(stage);
        } catch (IOException e) {
            e.printStackTrace();
            fail("IOException was thrown");
        }
    }

    @Test
    public void testAppStarts() throws IOException {
        assertDoesNotThrow(
                () -> {
                    interact(
                            () -> {
                                Stage stage = new Stage();
                                try {
                                    new TeamSchedulerApp().start(stage);
                                } catch (IOException e) {
                                    fail("IOException was thrown: " + e.getMessage());
                                }
                            });
                });
    }
}
