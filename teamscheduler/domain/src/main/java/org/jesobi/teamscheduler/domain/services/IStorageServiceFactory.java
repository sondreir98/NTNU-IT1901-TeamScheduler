package org.jesobi.teamscheduler.domain.services;

/**
 * Factory interface for creating StorageService instances.
 */
public interface IStorageServiceFactory {

  /**
   * Creates and returns an instance of StorageService.
   * @return an instance of StorageService
   */
  StorageService createStorageService();
}
