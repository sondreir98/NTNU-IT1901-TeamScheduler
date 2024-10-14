/*team-scheduler/ui/src/main/java/org/teamscheduler/PrimaryController.java */

package ui.controllers;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;

import core.models.Event;
import core.services.SchedulerService;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;
import ui.application.TeamSchedulerApp;
import ui.utils.QuarterHourProvider;
import ui.validators.UiValidator;

public class TeamSchedulerController {

    private SchedulerService schedulerService;

    public void setSchedulerService(SchedulerService schedulerService) {
        if (schedulerService == null) {
            throw new IllegalArgumentException("SchedulerService cannot be null");
        }
        this.schedulerService = schedulerService;
        updateCalendarView();
    }

    @FXML
    public void initialize() {
        QuarterHourProvider.populateComboBoxes(eventStartTimeComboBox, eventEndTimeComboBox);
        updateCalendarView();
    }

    @FXML
    void switchToAbout() throws IOException {
        TeamSchedulerApp.setRoot("ui/About");
    }

    @FXML
    public ListView<String> calendarListView;


    @FXML
    Button findMeetingButton;

    @FXML
    TextField eventNameField;

    @FXML
    DatePicker eventStartDatePicker;

    @FXML
    DatePicker eventEndDatePicker;
   
    @FXML
    ComboBox<String> eventStartTimeComboBox;
   
    @FXML
    ComboBox<String> eventEndTimeComboBox;


    // Getters and setters for testing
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

    public void handleAddEventForTesting() throws Exception {
        handleAddEvent();
    }

    public void handleRemoveEventForTesting() throws Exception {
        handleRemoveEvent();
    }

    private void updateCalendarView() {
        if (calendarListView != null) {
            calendarListView.getItems().clear();
            for (Event event : schedulerService.getEvents()) {
                calendarListView.getItems().add(event.toString());
            }
        } else {
            System.out.println("calendarListView is null/empty");
        }
    }

    @FXML
    private void handleAddEvent() throws Exception {
        String eventName = eventNameField.getText();
        LocalDate startDate = eventStartDatePicker.getValue();
        LocalDate endDate = eventEndDatePicker.getValue();

        if (eventName == null || eventName.isEmpty() || startDate == null || endDate == null) {
            System.out.println("Please fill all the fields.");
            return;
        }

        // Convert localdate to localdatetime
        LocalDateTime startDateTime = eventStartTimeComboBox.getValue() != null
                ? LocalDateTime.of(startDate, LocalDateTime.parse(eventStartTimeComboBox.getValue()).toLocalTime())
                : startDate.atStartOfDay();

        LocalDateTime endDateTime = eventEndTimeComboBox.getValue() != null
                ? LocalDateTime.of(endDate, LocalDateTime.parse(eventEndTimeComboBox.getValue()).toLocalTime())
                : endDate.atStartOfDay();

        try {
            UiValidator.validateEventTimes(startDateTime, endDateTime);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            System.out.println("Please select an end time at least 15 minutes after the start time.");
            return;
        }

        
        Event newEvent = new Event(eventName, startDateTime, endDateTime);
        schedulerService.addEvent(newEvent);
        updateCalendarView();

        try {
            schedulerService.saveEvents();
        } catch (IOException e) {
            showErrorAlert("Save error", "Couldnt save the events: " + e.getMessage());
        }

        // Clear field after add
        eventNameField.clear();
        eventStartDatePicker.setValue(null);
        eventEndDatePicker.setValue(null);
    }

    @FXML
    private void handleRemoveEvent() throws Exception {
        int selectedIndex = calendarListView.getSelectionModel().getSelectedIndex();
        if (selectedIndex >= 0) {
            schedulerService.getEvents().remove(selectedIndex);
            updateCalendarView();
            try {
                schedulerService.saveEvents();
            } catch (IOException e) {
                showErrorAlert("Save error", "Couldnt save the evetns " + e.getMessage());
            }

        } else {
            System.out.println("Choose an event to remove");
        }
    }

    @FXML
    private void handleAddCalendarFromFile() throws IOException, ClassNotFoundException {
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
                showErrorAlert("Save Error", "douldnt save to: " + e.getMessage());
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
                updateCalendarView();
                System.out.println("Events loaded from " + file.getAbsolutePath());
            } catch (IOException | ClassNotFoundException e) {
                showErrorAlert("Load Error", "Couldnt load events: " + e.getMessage());
            }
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

    public ListView<String> getCalendarListView() {
        return calendarListView;
    }
}
