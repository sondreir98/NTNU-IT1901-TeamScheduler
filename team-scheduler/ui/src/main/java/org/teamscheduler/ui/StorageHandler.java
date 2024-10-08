package org.teamscheduler.ui;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;
//import org.teamscheduler.core.Event;

import org.teamscheduler.core.Event;


public class StorageHandler {

    public void saveEvents(List<Event> events, String filePath) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
            oos.writeObject(events);
        }
    }

    @SuppressWarnings("unchecked")
    public List<Event> loadEvents(String filePath) throws IOException, ClassNotFoundException {
        List<Event> events;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {
            events = (List<Event>) ois.readObject();
        }
        return events;
    }

    public void saveEvents(List<Event> events) throws IOException {
        saveEvents(events, "events.ser");
    }

    public List<Event> loadEvents() {
        try {
            return loadEvents("events.ser");
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}
