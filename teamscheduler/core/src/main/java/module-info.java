module teamscheduler.core {
    requires com.fasterxml.jackson.databind; // Add Jackson module
    requires com.fasterxml.jackson.datatype.jsr310; // Jackson

    exports core.managers;
    exports core.models;
    exports core.services;
}
