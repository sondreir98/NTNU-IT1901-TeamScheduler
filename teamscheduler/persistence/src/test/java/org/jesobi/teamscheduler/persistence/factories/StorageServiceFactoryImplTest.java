package org.jesobi.teamscheduler.persistence.factories;

import org.jesobi.teamscheduler.domain.services.StorageService;
import org.jesobi.teamscheduler.persistence.implementations.StorageHandler;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;

class StorageServiceFactoryImplTest {

  @Test
  void testCreateStorageServiceReturnsStorageHandler() {
    StorageServiceFactoryImpl factory = new StorageServiceFactoryImpl();
    StorageService storageService = factory.createStorageService();

    assertInstanceOf(StorageHandler.class, storageService, "createStorageService should return an instance of StorageHandler");
  }
}
