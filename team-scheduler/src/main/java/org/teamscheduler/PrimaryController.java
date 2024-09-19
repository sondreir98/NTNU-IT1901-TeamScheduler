package org.teamscheduler;
import java.io.IOException;
import java.net.URL;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;

public class PrimaryController {

    @FXML
    private void switchToSecondary() throws IOException {
        TeamSchedulerApp.setRoot("secondary");
    }
    @FXML
    private ListView<String> calendarListView;

    @FXML
    private Button findMeetingButton;

    @FXML
    private void initialize() {
        // TODO: Implement initialize
        // Initialization logic, e.g., loading calendars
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



