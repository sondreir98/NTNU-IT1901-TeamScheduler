package org.jesobi.teamscheduler.ui.controllers;
import javafx.scene.control.DatePicker;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import org.jesobi.teamscheduler.domain.models.Event;
import org.jesobi.teamscheduler.domain.services.SchedulerService;
import org.jesobi.teamscheduler.restapi.client.EventAPIClient;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.io.File;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

public class TeamSchedulerControllerTest {

    @Mock
    private EventAPIClient mockEventAPIClient;

    @InjectMocks
    private TeamSchedulerController controller;

    @Mock
    private SchedulerService mockSchedulerService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);

        controller = new TeamSchedulerController();
        controller.setCalendarListView(new ListView<>());
        controller.setEventAPIClient(mockEventAPIClient);
        controller.setSchedulerService(mockSchedulerService);

        // Initialize all UI components
        controller.setEventNameField(new TextField("Meeting"));
        controller.setEventStartDatePicker(new DatePicker(LocalDate.now()));
        controller.setEventEndDatePicker(new DatePicker(LocalDate.now().plusDays(1)));
        controller.setDescriptionField(new TextField("Meeting description"));
        controller.setLocationField(new TextField("Meeting location"));
    }

    @Test
    public void testHandleAddEvent() throws Exception {
        // Arrange
        Event newEvent = new Event("Meeting", LocalDateTime.now(), LocalDateTime.now().plusDays(1));
        newEvent.setDescription("Mock description");
        newEvent.setLocation("Mock location");

        List<Event> mockEvents = List.of(newEvent);

        when(mockEventAPIClient.getAllEvents()).thenReturn(mockEvents);

        // Act
        controller.handleAddEventForTesting();

        // Assert
        verify(mockEventAPIClient, times(1)).addEvent(any(Event.class));
        verify(mockSchedulerService, times(1)).clearEvents();
        verify(mockEventAPIClient, atLeastOnce()).getAllEvents();
        assertEquals(1, controller.calendarListView.getItems().size());
    }

//     @Test
// public void testHandleRemoveEvent() throws Exception {
//     // Arrange
//     Event eventToRemove = new Event("Event 1", LocalDateTime.now(), LocalDateTime.now().plusDays(1));
//     eventToRemove.setId("12345");

//     // Step 1: Mock initial events and the delete call
//     when(mockEventAPIClient.getAllEvents())
//         .thenReturn(List.of(eventToRemove)) // Before deletion
//         .thenReturn(new ArrayList<>());    // After deletion (empty list)

//     // Step 2: Populate the calendar list view
//     controller.updateCalendarView();
//     controller.calendarListView.getSelectionModel().select(0); // Select the event to delete

//     // Act
//     controller.handleRemoveEventForTesting();

//     // Step 3: Verify interactions
//     verify(mockEventAPIClient, times(1)).deleteEvent("12345");
//     verify(mockSchedulerService, times(1)).clearEvents();
//     assertTrue(controller.calendarListView.getItems().isEmpty(),
//         "ListView should be empty after removing the event.");
// }

    

    @Test
    public void testHandleUpdateEvent() throws Exception {
        // Arrange
        Event existingEvent = new Event("Existing Event", LocalDateTime.now(), LocalDateTime.now().plusDays(1));
        existingEvent.setId("12345");
        List<Event> mockEvents = List.of(existingEvent);
        when(mockEventAPIClient.getAllEvents()).thenReturn(mockEvents);

        controller.updateCalendarView();
        controller.calendarListView.getSelectionModel().select(0);

        controller.eventNameField.setText("Updated Event");
        controller.eventStartDatePicker.setValue(LocalDate.now().plusDays(2));
        controller.eventEndDatePicker.setValue(LocalDate.now().plusDays(3));
        controller.descriptionField.setText("Updated Description");
        controller.locationField.setText("Updated Location");

        // Act
        controller.handleUpdateEvent();

        // Assert
        verify(mockEventAPIClient, times(1)).updateEvent(eq("12345"), any(Event.class));
        verify(mockSchedulerService, times(1)).clearEvents();
        verify(mockSchedulerService, times(1)).addEvent(any(Event.class));
    }

    @Test
    public void testHandleClearEvents() throws Exception {
        // Act
        controller.handleClearEvents();

        // Assert
        verify(mockEventAPIClient, times(1)).clearEvents();
        verify(mockSchedulerService, times(1)).clearEvents();
        assertTrue(controller.calendarListView.getItems().isEmpty());
    }

    @Test
    public void testUpdateCalendarView() throws Exception {
        // Arrange
        Event event1 = new Event("Event 1", LocalDateTime.now(), LocalDateTime.now().plusDays(1));
        Event event2 = new Event("Event 2", LocalDateTime.now().plusDays(2), LocalDateTime.now().plusDays(3));
        when(mockEventAPIClient.getAllEvents()).thenReturn(List.of(event1, event2));

        // Act
        controller.updateCalendarView();

        // Assert
        assertEquals(2, controller.calendarListView.getItems().size());
        assertTrue(controller.calendarListView.getItems().contains(event1.prettyPrint()));
        assertTrue(controller.calendarListView.getItems().contains(event2.prettyPrint()));
    }





    @Test
    public void testShowErrorAlert() {
        // Act
        controller.showErrorAlert("Test Error", "Test message");

        // Assert
        // Verify the console output or add a logger to capture messages.
        // This test just ensures the method doesn't throw exceptions.
    }
}
