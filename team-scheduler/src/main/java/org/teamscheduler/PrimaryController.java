package org.teamscheduler;
import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.time.LocalDateTime;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

public class PrimaryController {

    private TeamScheduler teamScheduler = new TeamScheduler();

    public void setTeamScheduler(TeamScheduler teamScheduler) {
        this.teamScheduler = teamScheduler;
        updateCalendarView();
    }
    @FXML
    private void switchToSecondary() throws IOException {
        TeamSchedulerApp.setRoot("secondary");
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

    @FXML
    private void initialize() {
        // Initialize, testdata for testing
        if (teamScheduler == null) {
            teamScheduler = new TeamScheduler();
        }
        Event event1 = new Event("TestEvent", LocalDateTime.now(), LocalDateTime.now().plusHours(1));
        teamScheduler.addEvent(event1);
        updateCalendarView();
    }


    private void updateCalendarView() {
        if (calendarListView != null) {
            calendarListView.getItems().clear();
            for (Event event : teamScheduler.getEvents()) {
                calendarListView.getItems().add(event.toString());
            }
        } else {
            System.out.println("calendarListView is null/empty");
        }
    }

    @FXML
    private void handleAddEvent() {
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
        teamScheduler.addEvent(newEvent);
        updateCalendarView();

        // Clear field after add
        eventNameField.clear();
        eventStartDatePicker.setValue(null);
        eventEndDatePicker.setValue(null);
    }

    @FXML
    private void handleRemoveEvent() {
        int selectedIndex = calendarListView.getSelectionModel().getSelectedIndex();
        if (selectedIndex >= 0) {
            teamScheduler.getEvents().remove(selectedIndex);
            updateCalendarView();
        } else {
            System.out.println("Choose an event to remove");
        }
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
    private void handleAddCalendarFromFile() {
        // TODO: implent handleAddCalendar
        // Logic to add a new calendar from file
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



