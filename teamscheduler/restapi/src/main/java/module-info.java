module teamscheduler.restapi {
  requires teamscheduler.domain;
  requires com.fasterxml.jackson.datatype.jsr310;
  requires com.fasterxml.jackson.databind;
  requires java.net.http;
  exports jesobi.teamscheduler.restapi;
}