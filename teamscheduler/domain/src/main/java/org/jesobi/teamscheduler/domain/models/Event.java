package org.jesobi.teamscheduler.domain.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.jesobi.teamscheduler.domain.utils.EventFormatter;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Represents an event with properties such as event name, start and end date-time,
 * description, and location. Each event has a unique identifier (UUID).
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Event implements Serializable {

    @JsonProperty("id")
    private String id;

    private String eventName;
    private LocalDateTime startDateTime;
    private LocalDateTime endDateTime;
    private String description;
    private String location;

    /**
     * Default constructor initializing the event with a unique identifier.
     */
    public Event() {
        this.id = UUID.randomUUID().toString();
    }

    /**
     * Constructor for creating an Event with specific properties.
     *
     * @param eventName the name of the event
     * @param startDateTime the starting date and time of the event
     * @param endDateTime the ending date and time of the event
     */
    @JsonCreator
    public Event(
        @JsonProperty("eventName") String eventName,
        @JsonProperty("startDateTime") LocalDateTime startDateTime,
        @JsonProperty("endDateTime") LocalDateTime endDateTime) {
        this();
        this.eventName = eventName;
        this.startDateTime = startDateTime;
        this.endDateTime = endDateTime;
    }

    /**
     * Gets the name of the event.
     *
     * @return the event name
     */
    public String getEventName() {
        return eventName;
    }

    /**
     * Sets the name of the event.
     *
     * @param eventName the event name to set
     */
    public void setEventName(String eventName) {
        this.eventName = eventName;
    }

    /**
     * Gets the unique identifier of the event.
     *
     * @return the event ID
     */
    @JsonProperty("id")
    public String getId() {
        return id;
    }

    /**
     * Sets the unique identifier of the event.
     *
     * @param id the event ID to set
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Gets the starting date and time of the event.
     *
     * @return the start date and time
     */
    public LocalDateTime getStartDateTime() {
        return startDateTime;
    }

    /**
     * Sets the starting date and time of the event.
     *
     * @param startDateTime the start date and time to set
     */
    public void setStartDateTime(LocalDateTime startDateTime) {
        this.startDateTime = startDateTime;
    }

    /**
     * Gets the ending date and time of the event.
     *
     * @return the end date and time
     */
    public LocalDateTime getEndDateTime() {
        return endDateTime;
    }

    /**
     * Sets the ending date and time of the event.
     *
     * @param endDateTime the end date and time to set
     */
    public void setEndDateTime(LocalDateTime endDateTime) {
        this.endDateTime = endDateTime;
    }

    /**
     * Gets the description of the event.
     *
     * @return the event description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the description of the event.
     *
     * @param description the event description to set
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Gets the location of the event.
     *
     * @return the event location
     */
    public String getLocation() {
        return location;
    }

    /**
     * Sets the location of the event.
     *
     * @param location the event location to set
     */
    public void setLocation(String location) {
        this.location = location;
    }

    /**
     * Generates a formatted string representation of this event instance, including details
     * such as the event name, start and end dates, and optional description and location.
     * The format is handled by {@link EventFormatter#prettyPrint(Event)}.
     *
     * @return a formatted string representing the event details
     */
    public String prettyPrint() {
        return EventFormatter.prettyPrint(this);
    }

    /**
     * Returns a string representation of the event, including all properties.
     *
     * @return the string representation of the event
     */
    @Override
    public String toString() {
        return "Event{" +
            "id='" + id + '\'' +
            ", eventName='" + eventName + '\'' +
            ", startDateTime=" + startDateTime +
            ", endDateTime=" + endDateTime +
            ", description='" + description + '\'' +
            ", location='" + location + '\'' +
            '}';
    }
}
