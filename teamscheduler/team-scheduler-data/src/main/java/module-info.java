module teamscheduler.data {
    requires teamscheduler.domain;

    requires java.net.http;
    requires com.fasterxml.jackson.datatype.jsr310;
    requires com.fasterxml.jackson.databind;

    exports teamscheduler.data;
    opens teamscheduler.data to teamscheduler.ui;
}
