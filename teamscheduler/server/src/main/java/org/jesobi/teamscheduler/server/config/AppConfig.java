package org.jesobi.teamscheduler.server.config;

import org.jesobi.teamscheduler.domain.services.StorageService;
import org.jesobi.teamscheduler.persistence.implementations.StorageHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public StorageService storageService() {
        return new StorageHandler(); // Registers StorageHandler as the implementation of StorageService
    }
}
