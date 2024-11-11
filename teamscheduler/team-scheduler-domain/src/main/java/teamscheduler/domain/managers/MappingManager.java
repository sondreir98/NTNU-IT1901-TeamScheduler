package teamscheduler.domain.managers;

import teamscheduler.domain.services.IMapEventService;


public class MappingManager {

  private final IMapEventService mapEventService;


  public MappingManager(IMapEventService mapEventService) {
    this.mapEventService = mapEventService;
  }

  public IMapEventService getMapEventService() {
    return this.mapEventService;
  }
}
