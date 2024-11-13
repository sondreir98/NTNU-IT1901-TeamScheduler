package org.jesobi.teamscheduler.ui.controllers;

import javafx.scene.control.TextField;
import org.jesobi.teamscheduler.ui.application.TeamSchedulerApp;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mockStatic;

public class AboutControllerTest {

    private AboutController controller;

    @BeforeEach
    public void setUp() {
        controller = new AboutController();
        controller.setEventNameField(new TextField());
    }

    @Test
    public void testSwitchToPrimary() {
        // Mock static TeamSchedulerApp.setRoot
        try (var mockedApp = mockStatic(TeamSchedulerApp.class)) {
            mockedApp.when(() -> TeamSchedulerApp.setRoot(Mockito.anyString())).then(invocation -> null); // plassholder

            // Verifiserer at ingen unntak blir kastet
            assertDoesNotThrow(() -> controller.switchToPrimary());
            mockedApp.verify(() -> TeamSchedulerApp.setRoot("ui/TeamScheduler"));
        }
    }

    @Test
    public void testEventNameFieldIsNotNull() {
        assertNotNull(controller.eventNameField, "eventNameField should be initialized");
    }
}
