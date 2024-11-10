## Architectural Choices

Our architectural approach is centered around loosely coupling individual modules to ensure flexibility, maintainability, and scalability. We aim to structure the project following the **Hexagonal Architecture** (Ports and Adapters), where dependencies point inward towards the core domain logic, keeping external layers decoupled from one another as much as possible.

---

## Module Purpose: Brief Overview

### **Domain Module**
- **Contents**:
   - **_Models_**: Event, SchedulerManager.
   - **_Interfaces_**: SchedulerService, StorageService.

- **Responsibilities**:
  - Holds the core business logic and domain models.
          Defines service interfaces without implementing them.

  - **Dependencies**:
          Does not depend on other modules.

### **Persistence Module**
- **Contents**:
   - **_Implementations_**: StorageHandler implements StorageService.
   - **_Utilities_**: EventMapper handles JSON serialization/deserialization using Jackson.

- **Responsibilities**:
  - Manages data persistence, abstracting away storage details from the domain logic. 
  - Depends on the domain module for models and interfaces.

- **Dependencies:**
  - Depends on the domain module (for Event and StorageService). 
  - Does not depend on the UI module.

#### **UI Module**
- **Contents:**
    - _**Application Entry Point**_: TeamSchedulerApp.
    - **_Controllers_**: TeamSchedulerController.
- **Responsibilities:**
  - Manages the user interface using JavaFX.
  - Interacts with the domain layer via SchedulerService.
- **Dependencies:**
  - Depends on the domain module to access business logic.
  - Injects implementations from the persistence module at runtime.

---

## Module Breakdown

1. **Domain Layer (Core Logic)**:
    - The **domain** module contains the business logic and core models (e.g., `SchedulerManager`, `Event`, `SchedulerService`, and `StorageService`).
    - **Key Feature**: This module **does not depend on any other module**, ensuring that the business logic remains independent of external concerns like persistence or user interface.
    - **Structure**:
        - `models`: Contains core entities like `Event`.
        - `services`: Defines interfaces, such as `SchedulerService` and `StorageService`, which establish clear contracts for external modules to interact with the core.
        - `managers`: Implements business logic, like `SchedulerManager`.
        - `validators`, `utils`: Support components for core operations.

2. **Persistence Layer**:
    - The **persistence** module is responsible for handling data storage. It relies on **Jackson** for JSON serialization and deserialization and depends on the **domain** module for accessing core models and services.
    - **Current State**: The persistence module uses `EventMapper` to map between storage representations and core models like `Event`.
    - **Goal**: By maintaining a unidirectional dependency on the core, we aim to keep data storage concerns separate from the business logic.
    - **Structure**:
        - `implementations`: Includes classes like `StorageHandler`, which handle data storage and retrieval.
        - `mappers`: Maps between JSON and core domain models (e.g., `EventMapper`).

3. **UI Layer**:
    - The **UI** module is responsible for the JavaFX-based user interface. It currently interacts with the **domain** module and indirectly uses **persistence** through the core interfaces.
    - **Current Focus**: We are working to **remove any direct dependencies on the persistence module** so that the UI interacts only with the domain layer, aligning with Hexagonal Architecture principles.
    - **Structure**:
        - `application`: Main entry point for JavaFX (e.g., `TeamSchedulerApp`).
        - `controllers`: Handles UI interactions, such as `TeamSchedulerController`, which communicates with the domain layer for business operations.

---

### Architectural Approach

We are progressively implementing a **Hexagonal Architecture**, aiming for the following setup:

- **Domain (core) module**: Contains all business logic, models, and services.
- **Persistence and UI modules**: Act as adapters that depend on the core but remain decoupled from each other.

The persistence module implements `StorageService`, which the core exposes. The UI interacts with core services exclusively, ensuring that any data handling is abstracted away through interfaces defined in the core.

Our layered approach is mostly clean but still in progress. Decoupling the UI from the persistence layer will ensure that each module adheres to the principles of loose coupling and inward-facing dependencies.

---

### Key Dependencies and Plugins

The following dependencies and plugins support the architecture and maintain consistency:

- **JavaFX**: Used in the UI module for building the user interface.
- **Jackson**: Used in the persistence module for JSON serialization and deserialization.
- **JUnit and Mockito**: Used in all modules for testing.

### Maven Plugins

Several Maven plugins facilitate the build and management of the project:

- **Maven Compiler Plugin**: Ensures compatibility with Java 17.
- **JavaFX Maven Plugin**: Simplifies JavaFX application execution.
- **SpotBugs and PMD Plugins**: Perform static code analysis to find bugs and enforce coding standards.
- **Jacoco Maven Plugin**: Measures test coverage.
- **Maven Toolchains Plugin**: Configures specific JDK versions, ensuring all team members use the correct environment.
- **Maven Wrapper Plugin**: Enforces a specific Maven version for build consistency across environments.

---

### Folder Structure

The project’s folder structure reflects its layered architecture, with clear boundaries between modules:

```
teamscheduler/
├── team-scheduler-domain/
│   ├── pom.xml
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/teamscheduler
│   │   │   │   └── domain/
│   │   │   │       ├── managers/
│   │   │   │       ├── models/
│   │   │   │       └── services/
│   │   └── test/
│   │       └── java/teamscheduler
├── team-scheduler-persistence/
│   ├── pom.xml
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/teamscheduler
│   │   │   │   └── persistence/
│   │   │   │       ├── implementations/
│   │   │   │       └── mappers/
│   │   └── test/
├── team-scheduler-ui/
│   ├── pom.xml
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/teamscheduler
│   │   │   │   └── ui/
│   │   │   │       ├── application/
│   │   │   │       └── controllers/
│   │   └── test/
└── pom.xml
```

---

### Conclusion

By following Hexagonal Architecture principles, the TeamScheduler project is structured to promote modularity and scalability. Each module is designed with clear responsibilities and boundaries, allowing for future growth and adaptability. The current focus remains on refining dependencies, particularly decoupling the UI layer from persistence. The use of tools such as Maven plugins and static analysis aids in maintaining a high standard of code quality and consistency across the development team.