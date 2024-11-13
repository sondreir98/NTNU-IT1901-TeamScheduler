module teamscheduler.persistence {
    requires teamscheduler.domain;
    requires spring.context;
    requires spring.beans;

    opens org.jesobi.teamscheduler.persistence.implementations to com.fasterxml.jackson.databind;

    exports org.jesobi.teamscheduler.persistence.implementations;
    exports org.jesobi.teamscheduler.persistence.factories;
}
