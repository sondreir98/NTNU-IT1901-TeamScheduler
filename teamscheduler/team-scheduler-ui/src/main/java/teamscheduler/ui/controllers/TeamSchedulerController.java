/*team-scheduler/ui/src/main/java/org/teamscheduler/PrimaryController.java */

package teamscheduler.ui.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;
import jesobi.teamscheduler.restapi.EventAPIClient;
import teamscheduler.domain.models.Event;
import teamscheduler.domain.services.SchedulerService;
import teamscheduler.ui.application.TeamSchedulerApp;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class TeamSchedulerController {

    private SchedulerService schedulerService;
    EventAPIClient eventAPIClient = new EventAPIClient();

    public void setSchedulerService(SchedulerService schedulerService) {
        if (schedulerService == null) {
            throw new IllegalArgumentException("SchedulerService cannot be null");
        }
        this.schedulerService = schedulerService;
        System.out.println("SchedulerService set in UI: " + schedulerService);
        updateCalendarView();
    }

    public void setEventAPIClient(EventAPIClient eventAPIClient) {
        this.eventAPIClient = eventAPIClient;
    }

    @FXML
    void switchToAbout() throws IOException {
        TeamSchedulerApp.setRoot("ui/About");
    }

    @FXML
    ListView<String> calendarListView;

    @FXML
    Button findMeetingButton;

    @FXML
    TextField eventNameField;

    @FXML
    DatePicker eventStartDatePicker;

    @FXML
    DatePicker eventEndDatePicker;

    @FXML
    TextField descriptionField;

    @FXML
    TextField locationField;


    public void setEventNameField(TextField eventNameField) {
        this.eventNameField = eventNameField;
    }

    public void setEventStartDatePicker(DatePicker eventStartDatePicker) {
        this.eventStartDatePicker = eventStartDatePicker;
    }

    public void setEventEndDatePicker(DatePicker eventEndDatePicker) {
        this.eventEndDatePicker = eventEndDatePicker;
    }

    public void setCalendarListView(ListView<String> calendarListView) {
        this.calendarListView = calendarListView;
    }

    public void setDescriptionField(TextField descriptionField) { this.descriptionField = descriptionField; }

    public void setLocationField(TextField locationField) { this.locationField = locationField; }

    public void handleAddEventForTesting() throws Exception {
        handleAddEvent();
    }

    public void handleRemoveEventForTesting() throws Exception {
        handleRemoveEvent();
    }

    public void updateCalendarView() {
        if (calendarListView != null) {
            calendarListView.getItems().clear();
            try {
                List<Event> events = eventAPIClient.getAllEvents();
                for (Event event : events) {
                    System.out.println("Adding event to view: " + event.getId()); // Debugging
                    calendarListView.getItems().add(event.toString());
                }
            } catch (Exception e) {
                showErrorAlert("Load Error", "Could not load events: " + e.getMessage());
            }
        } else {
            System.out.println("calendarListView is null/empty");
        }
    }

    @FXML
    void handleAddEvent() {
        String eventName = eventNameField.getText();
        LocalDate startDate = eventStartDatePicker.getValue();
        LocalDate endDate = eventEndDatePicker.getValue();
        String description = descriptionField.getText();
        String location = locationField.getText();

        if (eventName == null || eventName.isEmpty() || startDate == null || endDate == null) {
            System.out.println("Please fill all the fields.");
            return;
        }

        LocalDateTime startDateTime = startDate.atStartOfDay();
        LocalDateTime endDateTime = endDate.atStartOfDay();
        Event newEvent = new Event(eventName, startDateTime, endDateTime);
        newEvent.setDescription(description);
        newEvent.setLocation(location);

        try {
            // Add event via API
            eventAPIClient.addEvent(newEvent);

            // Fetch updated events from the server to ensure sync
            List<Event> updatedEvents = eventAPIClient.getAllEvents();

            // Sync with local SchedulerManager
            schedulerService.clearEvents();
            for (Event event : updatedEvents) {
                schedulerService.addEvent(event);
            }

            // Refresh the calendar view
            updateCalendarView();

            // Debug: Check local SchedulerManager state
            System.out.println("SchedulerManager events after sync: " + schedulerService.getEvents());
        } catch (Exception e) {
            showErrorAlert("Add Error", "Could not add event: " + e.getMessage());
        }

        // Clear fields
        eventNameField.clear();
        eventStartDatePicker.setValue(null);
        eventEndDatePicker.setValue(null);
        descriptionField.clear();
        locationField.clear();
    }



    @FXML
    void handleRemoveEvent() {
        int selectedIndex = calendarListView.getSelectionModel().getSelectedIndex();
        if (selectedIndex >= 0) {
            try {
                // Get event to delete
                Event event = eventAPIClient.getAllEvents().get(selectedIndex);
                System.out.println("Deleting event with ID: " + event.getId());

                // Remove from server
                eventAPIClient.deleteEvent(event.getId());

                // Fetch updated events from the server to ensure sync
                List<Event> updatedEvents = eventAPIClient.getAllEvents();

                // Sync with local SchedulerManager
                schedulerService.clearEvents();
                for (Event updatedEvent : updatedEvents) {
                    schedulerService.addEvent(updatedEvent);
                }

                // Refresh the calendar view
                updateCalendarView();

                // Debug: Check local SchedulerManager state
                System.out.println("SchedulerManager events after sync: " + schedulerService.getEvents());
            } catch (Exception e) {
                showErrorAlert("Delete Error", "Could not delete event: " + e.getMessage());
            }
        } else {
            System.out.println("Choose an event to remove");
        }
    }

    @FXML
    private void handleAddCalendarFromFile() throws ClassNotFoundException {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Load Events");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Calendar Files", "*.json"));
        File file = fileChooser.showOpenDialog(null);

        if (file != null) {
            try {
                schedulerService.loadEvents(file.getAbsolutePath());
                updateCalendarView();
            } catch (IOException e) {
                showErrorAlert("Load Error", "Could not load events: " + e.getMessage());
            }
        }
    }

    @FXML
    private void handleSaveEvents() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save Events");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Calendar Files", "*.json"));
        File file = fileChooser.showSaveDialog(null);
    
        if (file != null) {
            try {
                // Use the schedulerService to get and save events
                List<Event> events = schedulerService.getEvents();
                System.out.println("Events to save: " + events);
    
                schedulerService.saveEvents(file.getAbsolutePath());
                System.out.println("Events saved to " + file.getAbsolutePath());
            } catch (IOException e) {
                showErrorAlert("Save Error", "Couldn't save events to file: " + e.getMessage());
            }
        }
    }

    @FXML
    private void handleLoadEvents() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Load events");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Calendar files", "*.json"));
        File file = fileChooser.showOpenDialog(null);

        if (file != null) {
            try {
                System.out.println("Attempting to load events from: " + file.getAbsolutePath());

                // Step 1: Clear existing events in the server and SchedulerManager
                eventAPIClient.clearEvents(); // Clear server events
                schedulerService.clearEvents(); // Clear local SchedulerManager
                System.out.println("Cleared all events from the server and local SchedulerManager.");

                // Step 2: Load events from the file
                List<Event> loadedEvents = eventAPIClient.loadEventsFromFile(file);
                System.out.println("Events loaded from file: " + loadedEvents);

                // Step 3: Add loaded events to the server and SchedulerManager
                for (Event event : loadedEvents) {
                    eventAPIClient.addEvent(event); // Add to server
                    schedulerService.addEvent(event); // Add to local SchedulerManager
                }
                System.out.println("Loaded events synchronized with server and local SchedulerManager.");

                // Step 4: Refresh the calendar view
                updateCalendarView();
                System.out.println("Calendar view updated with loaded events.");

                // Debug: Check local SchedulerManager state
                System.out.println("SchedulerManager events after sync: " + schedulerService.getEvents());
            } catch (Exception e) {
                showErrorAlert("Load Error", "Could not load events: " + e.getMessage());
                // TODO: add proper logger
                e.printStackTrace(); // Log stack trace for debugging
            }
        }
    }


    @FXML
    private void handleClearEvents() {
        try {
            // Clear all events from the server
            eventAPIClient.clearEvents();
            System.out.println("All events cleared from the server.");

            // Clear all events from the local SchedulerManager
            schedulerService.clearEvents();
            System.out.println("All events cleared from the local SchedulerManager.");

            // Update the calendar view to reflect the changes
            updateCalendarView();
            System.out.println("Calendar view updated after clearing events.");
        } catch (Exception e) {
            showErrorAlert("Clear Error", "Could not clear events: " + e.getMessage());
            // TODO: add proper logger
            e.printStackTrace();
        }
    }

    @FXML
    void handleUpdateEvent() {
        int selectedIndex = calendarListView.getSelectionModel().getSelectedIndex();
        if (selectedIndex >= 0) {
            try {
                // Fetch the selected event
                Event selectedEvent = eventAPIClient.getAllEvents().get(selectedIndex);

                // Update fields based on UI input
                selectedEvent.setEventName(eventNameField.getText());
                selectedEvent.setStartDateTime(eventStartDatePicker.getValue().atStartOfDay());
                selectedEvent.setEndDateTime(eventEndDatePicker.getValue().atStartOfDay());
                selectedEvent.setDescription(descriptionField.getText());
                selectedEvent.setLocation(locationField.getText());

                // Call the API to update the event
                eventAPIClient.updateEvent(selectedEvent.getId(), selectedEvent);

                // Sync with server
                List<Event> updatedEvents = eventAPIClient.getAllEvents();

                // Clear and sync the local scheduler manager
                schedulerService.clearEvents();
                for (Event event : updatedEvents) {
                    schedulerService.addEvent(event);
                }

                // Refresh the calendar view
                updateCalendarView();

                // Debug output
                System.out.println("Event updated successfully: " + selectedEvent);
            } catch (Exception e) {
                showErrorAlert("Update Error", "Could not update event: " + e.getMessage());
            }
        } else {
            showErrorAlert("No Selection", "Please select an event to update.");
        }
    }




    private void showErrorAlert(String title, String message) {
        System.out.println(title + ": " + message);
    }
}
