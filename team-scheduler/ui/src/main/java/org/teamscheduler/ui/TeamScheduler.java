package org.teamscheduler.ui;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
//import org.teamscheduler.TeamSchedulerInterface;

import org.teamscheduler.core.TeamSchedulerInterface;


public class TeamScheduler implements TeamSchedulerInterface {
    
    
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private int groupSize;
    private TimeUnit minimumMeetingDuration;
    private TimeUnit maximumMeetingDuration;
    private int meetingFrequency;
    private int acceptableMinimumParticipants;


      //lagre events
    private List<Event> events = new ArrayList<>();
    private StorageHandler storageHandler;


    public TeamScheduler() {
        this(true); 
    }

    public TeamScheduler(boolean loadFromFile) {
        events = new ArrayList<>();
        storageHandler = new StorageHandler();
        if (loadFromFile) {
            loadEvents();
        }
    }


    // legge til
    public void addEvent(Event event) {
        events.add(event);
    }

    
    public void removeEvent(Event event) {
        events.remove(event);
    }

    public List<Event> getEvents() {
        return events;
    }

     // printe alle events (for testing)
     public void printEvents() {
        for (Event event : events) {
            System.out.println(event);
        }
    }

    public void saveEvents() throws IOException {
        storageHandler.saveEvents(events);
    }

    public void saveEvents(String filePath) throws IOException {
        storageHandler.saveEvents(events, filePath);
    }

    public void clearEvents() {
        events.clear();
    }

    public void loadEvents() {
        events = storageHandler.loadEvents();
    }

    public void loadEvents(String filePath) throws IOException, ClassNotFoundException {
        events = storageHandler.loadEvents(filePath);
    }


    

    @Override
    public void switchToSecondary() throws IOException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'switchToSecondary'");
    }

    @Override
    public void initialize() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'initialize'");
    }

    @Override
    public void handleAddCalendarStartDate() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'handleAddCalendarStartDate'");
    }

    @Override
    public void handleAddCalendarEndDate() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'handleAddCalendarEndDate'");
    }

    @Override
    public void handleAddMinimumMeetingDuration() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'handleAddMinimumMeetingDuration'");
    }

    @Override
    public void handleAddMaximumMeetingDuration() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'handleAddMaximumMeetingDuration'");
    }

    @Override
    public void handleAddMeetingFrequency(String option) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'handleAddMeetingFrequency'");
    }

    @Override
    public void switchToPrimary() throws IOException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'switchToPrimary'");
    }

    @Override
    public void handleCreateEvent() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'handleCreateEvent'");
    }
    
    public static void main(String[] args) {
        System.out.println("Hello, Team Scheduler!");
    }
}
