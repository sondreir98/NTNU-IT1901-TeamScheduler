/* (C)2024 */
package ui.controllers;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import core.models.Event;
import core.services.SchedulerService;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import javafx.scene.control.DatePicker;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

public class TeamSchedulerControllerTest {

    @Mock private SchedulerService mockSchedulerService;

    @InjectMocks private TeamSchedulerController controller;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);

        controller = new TeamSchedulerController();
        controller.setSchedulerService(mockSchedulerService);

        // Set mock fields
        controller.setEventNameField(new TextField("Meeting"));
        controller.setEventStartDatePicker(new DatePicker(LocalDate.now()));
        controller.setEventEndDatePicker(new DatePicker(LocalDate.now().plusDays(1)));
        controller.setCalendarListView(new ListView<>());
    }

    @Test
    public void testHandleAddEvent() throws Exception {
        // Arrange
        when(mockSchedulerService.getEvents()).thenReturn(new ArrayList<>());

        // Act
        controller.handleAddEventForTesting();

        // Assert
        verify(mockSchedulerService, times(1)).addEvent(any(Event.class));
        verify(mockSchedulerService, times(1)).saveEvents();
    }

    @Test
    public void testHandleRemoveEvent() throws Exception {
        // Arrange
        Event eventToRemove =
                new Event("Event 1", LocalDateTime.now(), LocalDateTime.now().plusHours(1));
        when(mockSchedulerService.getEvents()).thenReturn(new ArrayList<>(List.of(eventToRemove)));
        controller
                .calendarListView
                .getItems()
                .add(eventToRemove.toString()); // Add event to ListView
        controller.calendarListView.getSelectionModel().select(0);

        // Act
        controller.handleRemoveEventForTesting();

        // Assert
        verify(mockSchedulerService, times(1)).saveEvents();
        assertFalse(controller.calendarListView.getItems().contains(eventToRemove.toString()));
    }
}
