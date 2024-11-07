module teamscheduler.persistence {

    requires teamscheduler.domain;
    requires com.fasterxml.jackson.databind;
    requires com.fasterxml.jackson.datatype.jsr310;


    opens teamscheduler.persistence.implementations to com.fasterxml.jackson.databind;
    opens teamscheduler.persistence.mappers to com.fasterxml.jackson.databind;

    exports teamscheduler.persistence.implementations;
    exports teamscheduler.persistence.mappers;
}
