package org.jesobi.teamscheduler.persistence.factories;

import org.jesobi.teamscheduler.domain.services.IStorageServiceFactory;
import org.jesobi.teamscheduler.domain.services.StorageService;
import org.jesobi.teamscheduler.persistence.implementations.StorageHandler;

/**
 * Implementation of StorageServiceFactory that provides StorageHandler instances.
 */
public class StorageServiceFactoryImpl implements IStorageServiceFactory {

  @Override
  public StorageService createStorageService() {
    return new StorageHandler();
  }
}
