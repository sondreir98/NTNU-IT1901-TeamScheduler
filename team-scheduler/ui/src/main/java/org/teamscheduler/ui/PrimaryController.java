/*team-scheduler/ui/src/main/java/org/teamscheduler/PrimaryController.java */

package org.teamscheduler.ui;
import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.time.LocalDateTime;

import org.teamscheduler.core.Event;
import org.teamscheduler.core.SchedulerService;
import org.teamscheduler.core.TeamScheduler;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;
import java.io.File;

public class PrimaryController {

    private SchedulerService schedulerService;

   public void setSchedulerService(SchedulerService schedulerService) {
        this.schedulerService = schedulerService;
        updateCalendarView();
    }

    @FXML
    private void initialize() {
        if (schedulerService == null) {
            schedulerService = new TeamScheduler(); // Or inject it
        }
        try {
            schedulerService.loadEvents();
            updateCalendarView();
        } catch (Exception e) {
            System.out.println("No saved events found.");
        }
    }


    @FXML
    private void switchToSecondary() throws IOException {
        TeamSchedulerApp.setRoot("/secondary");
    }
    @FXML
    private ListView<String> calendarListView;

    @FXML
    private Button findMeetingButton;

    @FXML
    private TextField eventNameField;

    @FXML
    private DatePicker eventStartDatePicker;

    @FXML
    private DatePicker eventEndDatePicker;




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
        LocalDateTime startDateTime = startDate.atStartOfDay();
        LocalDateTime endDateTime = endDate.atStartOfDay();

        // adding
        Event newEvent = new Event(eventName, startDateTime, endDateTime);
        schedulerService.addEvent(newEvent);
        updateCalendarView();

        try {
            schedulerService.saveEvents();
            } 
        catch (IOException e) {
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

        }   else {
            System.out.println("Choose an event to remove");
        }
    }

    @FXML
    private void handleAddCalendarFromFile() throws IOException, ClassNotFoundException {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Load Events");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Calendar Files", "*.dat"));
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
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Calendar files", "*.dat"));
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
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Calendar files", "*.dat"));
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



    @FXML
    private void handleAddCalendarStartDate() {
        // TODO: Implement selectCalendarStartDate
        // Logic to select start date for calendar
    }

    @FXML
    private void handleAddCalendarEndDate() {
        // TODO: Implement selectCalendarEndDate
        // Logic to select end date for calendar
    }
    // Users must be able to add the following constraints to the meeting:
    // group size, start date, end date, minimum meeting duration, and maximum meeting duration, meeting freqency
    // Additional parameters: addAcceptableMinimumParticipants 

    @FXML
    private void handleAddMinimumMeetingDuration() {
        // TODO: Implement handleAddMinimumMeetingDuration
        // Parameter for the algorithm to find common free time
    }

    @FXML
    private void handleAddMaximumMeetingDuration() {
        // TODO: Implement handleAddMaximumMeetingDuration
        // Parameter for the algorithm to find common free time
    }

    @FXML
    private void handleAddMeetingFrequency(String option) {
        // TODO: Implement handleAddMeetingFrequency
        // Parameter for how often the meeting should occur and how many meetings should be scheduled
    }

    @FXML
    private void handleAddAcceptableMinimumParticipants() {
        // TODO: Implement handleAddAcceptableMinimumParticipants
        // Parameter for the algorithm to find common free time
        // The acceptable minimum number of participants for the meeting
    }
    

    @FXML
    private void handleAddCalendarFromURL(URL url) {
        // TODO: Implement handleAddCalendarFromURL
    }

    @FXML
    private void uploadCalendarFile() {
        // TODO: Implement uploadCalendarFile
        // Uploads a calendar file.
        // Accepts: "".ical", ". ics" and ". ifb"
    }

    @FXML
    private void handleFindMeeting() {
        // TODO: Implement handleFindMeeting
        // Logic to find common free time
    }
}



