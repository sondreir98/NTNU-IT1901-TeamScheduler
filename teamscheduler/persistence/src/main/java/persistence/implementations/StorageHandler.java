package persistence.implementations;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.type.CollectionType;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import core.services.StorageService;
import core.models.Event;
// TODO: remove dependency on core.models.Event by using EventMapper
//import persistence.mappers.EventMapper;


public class StorageHandler implements StorageService {
    
    //Maybe this path should be relative?
    private static final String DEFAULT_FILE_PATH = "events.json";
    private final ObjectMapper mapper;
    
    /**
     * Constructs a new StorageHandler instance.
     * Initializes the ObjectMapper and configures it to handle Java 8 date and time types.
     * Disables the serialization of dates as timestamps.
     */
    public StorageHandler() {
        this.mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
       
        // After registering the module
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }

   
    @Override
    public void saveEvents(List<Event> events, String filePath) throws IOException {
        mapper.writerWithDefaultPrettyPrinter().writeValue(new File(filePath), events);
    }

   
    @Override
    public void saveEvents(List<Event> events) throws IOException {
        saveEvents(events, DEFAULT_FILE_PATH);
    }


    @Override
    public List<Event> loadEvents(String filePath) throws IOException {
        File file = new File(filePath);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        CollectionType listType = mapper.getTypeFactory().constructCollectionType(List.class, Event.class);
        return mapper.readValue(file, listType);
    }
  
    @Override
    public List<Event> loadEvents() throws IOException {
        return loadEvents(DEFAULT_FILE_PATH);
    }

}
