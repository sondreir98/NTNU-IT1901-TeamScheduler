/*team-scheduler/ui/src/main/java/org/teamscheduler/PrimaryController.java */

package org.jesobi.teamscheduler.ui.controllers;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.jesobi.teamscheduler.domain.models.Event;
import org.jesobi.teamscheduler.domain.services.SchedulerService;
import org.jesobi.teamscheduler.restapi.client.EventAPIClient;
import org.jesobi.teamscheduler.ui.application.TeamSchedulerApp;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;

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
                    calendarListView.getItems().add(event.prettyPrint());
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
            eventAPIClient.addEvent(newEvent);
            List<Event> updatedEvents = eventAPIClient.getAllEvents();
            schedulerService.clearEvents();
            for (Event event : updatedEvents) {
                schedulerService.addEvent(event);
            }
            updateCalendarView();
            System.out.println("SchedulerManager events after sync: " + schedulerService.getEvents());
        } catch (Exception e) {
            showErrorAlert("Add Error", "Could not add event: " + e.getMessage());
        }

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
                Event event = eventAPIClient.getAllEvents().get(selectedIndex);
                System.out.println("Deleting event with ID: " + event.getId());
                eventAPIClient.deleteEvent(event.getId());
                List<Event> updatedEvents = eventAPIClient.getAllEvents();
                schedulerService.clearEvents();

                for (Event updatedEvent : updatedEvents) {
                    schedulerService.addEvent(updatedEvent);
                }
                updateCalendarView();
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

                //eventAPIClient.clearEvents();
                //schedulerService.clearEvents();
                System.out.println("Cleared all events from the server and local SchedulerManager.");

                List<Event> loadedEvents = eventAPIClient.loadEventsFromFile(file);
                System.out.println("Events loaded from file: " + loadedEvents);

                for (Event event : loadedEvents) {
                    eventAPIClient.addEvent(event);
                    schedulerService.addEvent(event);
                }
                System.out.println("Loaded events synchronized with server and local SchedulerManager.");

                updateCalendarView();
                System.out.println("Calendar view updated with loaded events.");

                System.out.println("SchedulerManager events after sync: " + schedulerService.getEvents());
            } catch (Exception e) {
                showErrorAlert("Load Error", "Could not load events: " + e.getMessage());
                // TODO: add proper logger
                e.printStackTrace();
            }
        }
    }


    @FXML
    private void handleClearEvents() {
        try {
            eventAPIClient.clearEvents();
            System.out.println("All events cleared from the server.");
            schedulerService.clearEvents();
            System.out.println("All events cleared from the local SchedulerManager.");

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
                Event selectedEvent = eventAPIClient.getAllEvents().get(selectedIndex);
                selectedEvent.setEventName(eventNameField.getText());
                selectedEvent.setStartDateTime(eventStartDatePicker.getValue().atStartOfDay());
                selectedEvent.setEndDateTime(eventEndDatePicker.getValue().atStartOfDay());
                selectedEvent.setDescription(descriptionField.getText());
                selectedEvent.setLocation(locationField.getText());
                eventAPIClient.updateEvent(selectedEvent.getId(), selectedEvent);
                List<Event> updatedEvents = eventAPIClient.getAllEvents();

                schedulerService.clearEvents();
                for (Event event : updatedEvents) {
                    schedulerService.addEvent(event);
                }

                updateCalendarView();

                System.out.println("Event updated successfully: " + selectedEvent);
            } catch (Exception e) {
                showErrorAlert("Update Error", "Could not update event: " + e.getMessage());
            }
        } else {
            showErrorAlert("No Selection", "Please select an event to update.");
        }
    }

    @FXML
    void handleRefreshEvents() {
        try {
            // Fetch the latest events from the server
            List<Event> updatedEvents = eventAPIClient.getAllEvents();

            // Sync with the local SchedulerManager
            schedulerService.clearEvents();
            for (Event event : updatedEvents) {
                schedulerService.addEvent(event);
            }

            // Update the calendar view
            updateCalendarView();

            // Debugging logs
            System.out.println("SchedulerManager events after refresh: " + schedulerService.getEvents());
        } catch (Exception e) {
            showErrorAlert("Refresh Error", "Could not refresh events: " + e.getMessage());
        }
    }

    private void showErrorAlert(String title, String message) {
        System.out.println(title + ": " + message);
    }
}
