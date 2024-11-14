## Architectural Choices

Our architectural approach centers dependency inversion between layers (individual modules) to ensure loose coupling between modules. We aim to follow **Clean Architecture** principles, organizing the project with clear boundaries to keep core business logic independent from external concerns like persistence and user interface. Although it does not strictly implement Hexagonal Architecture, the structure promotes clean code and separation of concerns.

---

### Module Breakdown

1. **Domain Layer (Core Logic)**:
   - The **domain** module contains the essential business logic and core models (e.g., `SchedulerManager`, `Event`, `SchedulerService`, and `StorageService`).
   - **Key Feature**: This module **does not depend on any other module**, ensuring the business logic remains independent of persistence and UI concerns.
   - **Structure**:
      - `models`: Contains core entities like `Event`.
      - `services`: Defines interfaces like `SchedulerService` and `StorageService`, establishing clear contracts for other modules to interact with the core.
      - `managers`: Implements the primary business logic, including `SchedulerManager`, which coordinates core operations.
      - `validators` and `utils`: Support components that aid in core operations without external dependencies.

2. **Persistence Layer**:
   - The **persistence** module handles data storage and retrieval, relying on **Jackson** for JSON serialization and deserialization. It depends on the **domain** module for accessing core models and services.
   - **Role**: The persistence module is an adapter that interacts with core entities (e.g., `Event`) through interfaces defined in the domain, maintaining separation between data storage and business logic.
   - **Structure**:
      - `implementations`: Contains classes like `StorageHandler`, which manage file storage and retrieval of events.
      - `mappers`: Maps between JSON data and core models, like `EventMapper`.

3. **UI Layer**:
   - The **UI** module provides a JavaFX-based user interface, interacting with the **domain** module for business operations. The UI relies on the **domain** layer, avoiding direct dependencies on persistence.
   - **Current Goal**: The UI is designed to remain independent of persistence by interacting exclusively with services defined in the core, promoting a clean separation of concerns.
   - **Structure**:
      - `application`: Contains the main entry point for JavaFX (e.g., `TeamSchedulerApp`).
      - `controllers`: Manages UI interactions, such as `TeamSchedulerController`, which communicates with core services (e.g., `SchedulerManager`) for event management.

4. **REST API Layer**:
   - The **restapi** module enables client-side communication with the server, using HTTP requests to interact with backend services. It provides CRUD operations for event data, allowing the UI to synchronize data with the server.
   - **Structure**:
      - `client`: Contains classes like `EventAPIClient`, which manages API requests to retrieve, add, update, or delete event data on the server.

5. **Server Layer**:
   - The **server** module provides backend services for data management, built with Spring Boot. It exposes RESTful endpoints for CRUD operations, interacting with the **domain** layer to process and store event data.
   - **Structure**:
      - `ServerApplication.java`: Main entry point for the Spring Boot server.
      - `controllers`: Defines REST endpoints (e.g., `EventController`) for handling requests related to event management.
      - `services`: Implements server-side business logic (e.g., `EventService`), coordinating with persistence and domain layers.

---

### Architectural Approach

We follow a **Clean Architecture** approach with the following key principles:

- **Core Independence**: The domain module contains all business logic, models, and interfaces, remaining independent of external modules.
- **Adapters for Persistence and UI**: Persistence and UI modules act as adapters, depending on the core without direct dependencies on each other.

The persistence module implements `StorageService`, accessed by the domain layer. The UI layer interacts with core services through the domain, ensuring that data handling remains abstracted by core interfaces.

This layered structure fosters a clean separation of concerns, promoting modularity, maintainability, and scalability.


### Architectural Approach

We are progressively implementing a **Hexagonal Architecture**, aiming for the following setup:

- **Domain (core) module**: Contains all business logic, models, and services.
- **Persistence and UI modules**: Act as adapters that depend on the core but remain decoupled from each other.

The persistence module implements `StorageService`, which the core exposes. The UI interacts with core services exclusively, ensuring that any data handling is abstracted away through interfaces defined in the core.

Our layered approach is mostly clean but still in progress. Decoupling the UI from the persistence layer will ensure that each module adheres to the principles of loose coupling and inward-facing dependencies.

---

### Folder Structure

The project’s folder structure reflects its layered architecture, with clear boundaries between modules:

```
teamscheduler/
├── CONTRIBUTE.md
├── architecture.md
├── checkstyle.xml
├── devfile.yaml
├── domain/
│   ├── pom.xml <-- Domain module's POM
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/org/jesobi/teamscheduler/domain/
│   │   │   │   ├── managers/
│   │   │   │   │   └── SchedulerManager.java
│   │   │   │   ├── mappers/
│   │   │   │   │   └── EventMapper.java
│   │   │   │   ├── models/
│   │   │   │   │   └── Event.java
│   │   │   │   ├── services/
│   │   │   │   │   ├── IStorageServiceFactory.java
│   │   │   │   │   ├── SchedulerService.java
│   │   │   │   │   └── StorageService.java
│   │   │   │   └── utils/
│   │   │   │       ├── EventDateFormatter.java
│   │   │   │       └── EventFormatter.java
│   │   └── test/
│   │       └── java/org/jesobi/teamscheduler/domain/
│   │           ├── managers/
│   │           │   └── SchedulerManagerTest.java
│   │           ├── mappers/
│   │           │   └── EventMapperTest.java
│   │           └── models/
│   │               └── EventTest.java
├── persistence/
│   ├── events.json
│   ├── pom.xml <-- Persistence module's POM
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/org/jesobi/teamscheduler/persistence/
│   │   │   │   ├── factories/
│   │   │   │   │   └── StorageServiceFactoryImpl.java
│   │   │   │   └── implementations/
│   │   │   │       └── StorageHandler.java
│   │   └── test/
│   │       └── java/org/jesobi/teamscheduler/persistence/
│   │           ├── factories/
│   │           │   └── StorageServiceFactoryImplTest.java
│   │           └── implementations/
│   │               └── StorageHandlerTest.java
├── restapi/
│   ├── pom.xml <-- REST API module's POM
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/org/jesobi/teamscheduler/restapi/
│   │   │   │   └── client/
│   │   │   │       └── EventAPIClient.java
│   │   └── test/
│   │       └── java/org/jesobi/teamscheduler/restapi/
│   │           └── client/
│   │               └── EventAPIClientTest.java
├── server/
│   ├── pom.xml <-- Server module's POM
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/org/jesobi/teamscheduler/server/
│   │   │   │   ├── ServerApplication.java
│   │   │   │   ├── config/
│   │   │   │   │   └── AppConfig.java
│   │   │   │   ├── controllers/
│   │   │   │   │   └── EventController.java
│   │   │   │   └── services/
│   │   │   │       └── EventService.java
│   │   └── test/
│   │       └── java/org/jesobi/teamscheduler/server/
│   │           ├── controllers/
│   │           │   └── EventControllerTest.java
│   │           └── services/
│   │               └── EventServiceTest.java
├── ui/
│   ├── pom.xml <-- UI module's POM
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/org/jesobi/teamscheduler/ui/
│   │   │   │   ├── application/
│   │   │   │   │   └── TeamSchedulerApp.java
│   │   │   │   └── controllers/
│   │   │   │       ├── AboutController.java
│   │   │   │       └── TeamSchedulerController.java
│   │   └── test/
│   │       └── java/org/jesobi/teamscheduler/ui/
│   │           ├── application/
│   │           │   └── TeamSchedulerAppTest.java
│   │           └── controllers/
│   │               ├── AboutControllerTest.java
│   │               └── TeamSchedulerControllerTest.java
├── pom.xml <-- Parent POM for DependencyManagement and PluginManagement
└── mvnw <-- Ensures the appropriate Maven version
```

---

### Conclusion

By following Hexagonal Architecture principles, the TeamScheduler project is structured to promote modularity and scalability. Each module is designed with clear responsibilities and boundaries, allowing for future growth and adaptability. The current focus remains on refining dependencies, particularly decoupling the UI layer from persistence. The use of tools such as Maven plugins and static analysis aids in maintaining a high standard of code quality and consistency across the development team.