module teamscheduler.persistence {
    requires teamscheduler.domain;
    requires com.fasterxml.jackson.databind;
    requires com.fasterxml.jackson.datatype.jsr310;
    requires spring.context;
    requires spring.beans;

    opens org.jesobi.teamscheduler.persistence.implementations to com.fasterxml.jackson.databind;

    exports org.jesobi.teamscheduler.persistence.implementations;
}
