module teamscheduler.restapi {
  requires teamscheduler.domain;

  requires java.net.http;
  exports org.jesobi.teamscheduler.restapi.client;
}