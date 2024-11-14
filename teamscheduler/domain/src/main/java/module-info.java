module teamscheduler.domain {
    requires com.fasterxml.jackson.databind;
    requires com.fasterxml.jackson.datatype.jsr310;

    requires spring.context;
    requires spring.beans;
    requires spring.core;

    exports org.jesobi.teamscheduler.domain.managers;
    exports org.jesobi.teamscheduler.domain.models;
    exports org.jesobi.teamscheduler.domain.services;
    exports org.jesobi.teamscheduler.domain.mappers;
}
