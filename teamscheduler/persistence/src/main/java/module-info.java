module teamscheduler.persistence {
    
    requires teamscheduler.core;
    requires com.fasterxml.jackson.databind;
    requires com.fasterxml.jackson.datatype.jsr310;
    // should the other jackson modules be required here?
    exports persistence.implementations;
}
