package org.teamscheduler.core;

import java.io.IOException;

public interface TeamSchedulerInterface {
    public void switchToSecondary() throws IOException;
    public void initialize();
    public void handleAddCalendarStartDate();
    public void handleAddCalendarEndDate();
    public void handleAddMinimumMeetingDuration();
    public void handleAddMaximumMeetingDuration();
    public void handleAddMeetingFrequency(String option);
    public void switchToPrimary() throws IOException;
    public void handleCreateEvent();
}
