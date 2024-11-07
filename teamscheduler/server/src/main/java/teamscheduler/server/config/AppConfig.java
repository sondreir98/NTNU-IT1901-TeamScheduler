package teamscheduler.server.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import teamscheduler.domain.services.StorageService;
import teamscheduler.persistence.implementations.StorageHandler;

@Configuration
public class AppConfig {

    @Bean
    public StorageService storageService() {
        return new StorageHandler(); // Registers StorageHandler as the implementation of StorageService
    }
}
