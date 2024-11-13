module teamscheduler.domain {
    requires com.fasterxml.jackson.databind;
    requires com.fasterxml.jackson.datatype.jsr310;

    requires spring.context;
    requires spring.beans;
    requires spring.core;

    exports teamscheduler.domain.managers;
    exports teamscheduler.domain.models;
    exports teamscheduler.domain.services;
    exports teamscheduler.domain.mappers;
}
