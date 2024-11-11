/*team-scheduler/ui/src/main/java/org/teamscheduler/PrimaryController.java */

package teamscheduler.ui.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;
import teamscheduler.data.EventAPIClient;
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
    private EventAPIClient eventAPIClient;

    public void setSchedulerService(SchedulerService schedulerService) {
        if (schedulerService == null) {
            throw new IllegalArgumentException("SchedulerService cannot be null");
        }
        this.schedulerService = schedulerService;
        updateCalendarView();
    }


  public void setEventAPIClient(EventAPIClient eventAPIClient) {
        if (eventAPIClient == null) {
            throw new IllegalArgumentException("EventAPIClient cannot be null");
        }
        this.eventAPIClient = eventAPIClient;
    }

    @FXML
    void switchToAbout() throws IOException {
        TeamSchedulerApp.setRoot("ui/About");
    }

    @FXML
    ListView<String> calendarListView;


    @FXML
    TextField eventNameField;

    @FXML
    DatePicker eventStartDatePicker;

    @FXML
    DatePicker eventEndDatePicker;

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

    public void handleAddEventForTesting() {
        handleAddEvent();
    }

    public void handleRemoveEventForTesting() {
        handleRemoveEvent();
    }

    public void updateCalendarView() {
        if (calendarListView != null) {
            calendarListView.getItems().clear();
            try {
                // Fetch all events using EventAPIClient
                for (Event event : eventAPIClient.getAllEvents()) {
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

        if (eventName == null || eventName.isEmpty() || startDate == null || endDate == null) {
            System.out.println("Please fill all the fields.");
            return;
        }

        LocalDateTime startDateTime = startDate.atStartOfDay();
        LocalDateTime endDateTime = endDate.atStartOfDay();
        Event newEvent = new Event(eventName, startDateTime, endDateTime);

        try {
            // Use EventAPIClient to add the event via REST API
            eventAPIClient.addEvent(newEvent);
            updateCalendarView(); // Refresh view after adding
        } catch (Exception e) {
            showErrorAlert("Add Error", "Could not add event: " + e.getMessage());
        }

        // Clear fields
        eventNameField.clear();
        eventStartDatePicker.setValue(null);
        eventEndDatePicker.setValue(null);
    }

    @FXML
    void handleRemoveEvent() {
        int selectedIndex = calendarListView.getSelectionModel().getSelectedIndex();
        if (selectedIndex >= 0) {
            try {
                // Get the selected event
                Event event = eventAPIClient.getAllEvents().get(selectedIndex);
                eventAPIClient.deleteEvent(event.getId()); // Delete by ID
                updateCalendarView(); // Refresh after deletion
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
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Calendar files", "*.json"));
        File file = fileChooser.showSaveDialog(null);

        if (file != null) {
            try {
                schedulerService.saveEvents(file.getAbsolutePath());
                System.out.println("Events saved to " + file.getAbsolutePath());
            } catch (IOException e) {
                showErrorAlert("Save Error", "could not save to: " + e.getMessage());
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
                schedulerService.loadEvents(file.getAbsolutePath());
                List<Event> events = schedulerService.getEvents();
                addToAPIEventsIfAbsent(events);
                updateCalendarView();
                System.out.println("Events loaded from " + file.getAbsolutePath());
            } catch (IOException | ClassNotFoundException e) {
                showErrorAlert("Load Error", "Couldnt load events: " + e.getMessage());
            }
        }
    }

    private void addToAPIEventsIfAbsent(List<Event> events) {
      try {
        List<Event> apiEvents = eventAPIClient.getAllEvents();
        events.stream()
            .filter(e -> !apiEvents.contains(e))
            .forEach(e -> {
              try {
                eventAPIClient.addEvent(e);
              } catch (Exception ex) {
                ex.printStackTrace();
                showErrorAlert("Add Error", "Could not add event: " + ex.getMessage());
              }
            });
      } catch (Exception e) {
        showErrorAlert("Load Error", "Could not load events from API: " + e.getMessage());
      }
    }

    @FXML
    private void handleClearEvents() {
        schedulerService.clearEvents();
        updateCalendarView();
        try {
            schedulerService.saveEvents();
        } catch (Exception e) {
            showErrorAlert("Svae error", "Couldnt save event: " + e.getMessage());
        }
    }

    private void showErrorAlert(String title, String message) {
        System.out.println(title + ": " + message);
    }
}
