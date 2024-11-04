module teamscheduler.persistence {

    requires teamscheduler.domain;
    requires com.fasterxml.jackson.databind;
    requires com.fasterxml.jackson.datatype.jsr310;

    opens teamscheduler.persistence.implementations to com.fasterxml.jackson.databind,
            com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

    opens teamscheduler.persistence.mappers to com.fasterxml.jackson.databind,
            com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

    // should the other jackson modules be required here?
    exports teamscheduler.persistence.implementations;
    exports teamscheduler.persistence.mappers;
}
