module teamscheduler.domain {
    requires com.fasterxml.jackson.databind; // Add Jackson module
    requires com.fasterxml.jackson.datatype.jsr310; // Jackson
    requires spring.context;
    requires spring.beans;

    exports teamscheduler.domain.managers;
    exports teamscheduler.domain.models;
    exports teamscheduler.domain.services;
  exports teamscheduler.domain.mappers;
}
