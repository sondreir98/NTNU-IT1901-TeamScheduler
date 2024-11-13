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

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.mockito.ArgumentMatchers.any;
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
        controller.setSchedulerService(mockSchedulerService); // Inject mock SchedulerService

        // Initialize all UI components
        controller.setEventNameField(new TextField("Meeting"));
        controller.setEventStartDatePicker(new DatePicker(LocalDate.now()));
        controller.setEventEndDatePicker(new DatePicker(LocalDate.now().plusDays(1)));
        controller.setDescriptionField(new TextField("Meeting description"));
        controller.setLocationField(new TextField("Meeting location"));
    }



    @Test
    public void testHandleAddEvent() throws Exception {
        // Arrange: Create a mock Event object to add
        Event newEvent = new Event("Meeting", LocalDateTime.now(), LocalDateTime.now().plusHours(1));
        newEvent.setDescription("Mock description");
        newEvent.setLocation("Mock location");

        // Act
        controller.handleAddEventForTesting();

        // Assert
        verify(mockEventAPIClient, times(1)).addEvent(any(Event.class));
    }



    @Test
    public void testHandleRemoveEvent() throws Exception {
        // Arrange: Create a mock Event to remove
        Event eventToRemove = new Event("Event 1", LocalDateTime.now(), LocalDateTime.now().plusHours(1));
        eventToRemove.setId("12345");
        List<Event> mockEvents = new ArrayList<>(List.of(eventToRemove));

        // Mock the API client to return this event list before deletion
        when(mockEventAPIClient.getAllEvents()).thenReturn(mockEvents);

        // Populate the ListView and select the item to delete
        controller.updateCalendarView();
        controller.calendarListView.getSelectionModel().select(0); // Select the item to delete

        // Act: Perform the delete action
        controller.handleRemoveEventForTesting();

        // Verify that deleteEvent was called on mockEventAPIClient
        verify(mockEventAPIClient, times(1)).deleteEvent(eventToRemove.getId());

        // Verify schedulerService clearEvents is called
        verify(mockSchedulerService, times(1)).clearEvents();

        // Simulate the API returning an updated empty list after deletion
        when(mockEventAPIClient.getAllEvents()).thenReturn(new ArrayList<>());

        // Refresh the view to reflect the deletion
        controller.updateCalendarView();

        // Assert: Confirm the ListView no longer contains the deleted event
        assertFalse(controller.calendarListView.getItems().contains(eventToRemove.toString()),
            "ListView should no longer contain the deleted event.");
    }
}
