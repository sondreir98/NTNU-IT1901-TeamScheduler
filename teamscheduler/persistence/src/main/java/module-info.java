module teamscheduler.persistence {
    requires teamscheduler.core;
    requires com.fasterxml.jackson.databind;
    requires com.fasterxml.jackson.datatype.jsr310;

    opens persistence.implementations to
            com.fasterxml.jackson.databind,
            com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
    opens persistence.mappers to
            com.fasterxml.jackson.databind,
            com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

    // should the other jackson modules be required here?
    exports persistence.implementations;
    exports persistence.mappers;
}
