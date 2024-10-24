### Architectural Choices

Our architectural approach is centered around loosely coupling individual modules to ensure flexibility, maintainability, and scalability. We aim to structure the project following the **Hexagonal Architecture** (Ports and Adapters), where dependencies point inward towards the core domain logic, keeping external layers decoupled from one another as much as possible.

#### Module Breakdown:

1. **Core Module (Domain Logic)**:
   - The **core** module contains the business logic and domain models (e.g., `SchedulerManager`, `Event`, `SchedulerService`, and `StorageService`).
   - **Key Feature**: The core module **does not** depend on any other module, ensuring that the business logic remains independent of external concerns like persistence or user interface.
   - **Structure**:
     - `models`: Contains core entities like `Event`.
     - `services`: Defines interfaces such as `SchedulerService` and `StorageService`, which provide clear contracts for external modules to interact with the core.
     - `managers`: Implements business logic, like `SchedulerManager`.
     - `validators`, `utils`: Supportive components for core operations.

2. **Persistence Module**:
   - The **persistence** module is responsible for handling data storage. It depends on the **core** module for accessing domain models and services.
   - **Current State**: The persistence module relies on **EventMapper** to map between storage representations and core models like `Event`.
   - **Goal**: By maintaining a unidirectional dependency on the core, we aim to keep data storage concerns separate from business logic.
   - **Structure**:
     - `implementations`: Includes classes like `StorageHandler` that handle actual data storage and retrieval.
     - `mappers`: Maps between persistence formats and core domain models (e.g., `EventMapper`).

3. **UI Module**:
   - The **UI** module handles the user interface and interaction logic. It currently depends on both the **core** and **persistence** modules.
   - **Current Focus**: We are working to **remove the direct dependency on the persistence module**, so that the UI only interacts with the core module, aligning with the principles of Hexagonal Architecture.
   - **Structure**:
     - `application`: Main entry point (e.g., `TeamSchedulerApp`).
     - `controllers`: Handles UI interactions (e.g., `TeamSchedulerController`).

#### Architectural Approach

We are striving to fully implement a **Hexagonal Architecture** where:
- **Core module** contains the domain logic and services.
- **Persistence** and **UI** modules act as adapters that depend on the core.
- The persistence module acts as an implementation of the `StorageService`, while the UI interacts with core services.

Although our architecture is not yet fully hexagonal (since the UI module currently interacts with the persistence layer directly), we are in the process of restructuring to ensure that **all dependencies point inward**. This will allow the UI to only depend on the core, with persistence abstracted away through services provided by the core module.

Our layered approach has been mostly clean, but the goal is to decouple the UI from persistence, ensuring that each module adheres strictly to the principles of loose coupling and inward-facing dependencies.

#### Project Structure Overview

Here is a snapshot of our current project structure:

```
teamscheduler
├── core
│   ├── managers
│   │   └── SchedulerManager.java
│   ├── models
│   │   └── Event.java
│   ├── services
│   │   └── StorageService.java
│   └── utils
├── persistence
│   ├── implementations
│   │   └── StorageHandler.java
│   └── mappers
│       └── EventMapper.java
└── ui
    ├── application
    │   └── TeamSchedulerApp.java
    └── controllers
        └── TeamSchedulerController.java
```
This structure aims to progressively refactoring the other modules to follow the principles of **Hexagonal Architecture**. By decoupling the layers and maintaining clear service boundaries, we aim to achieve a modular and scalable system that adheres to clean architectural principles, aiming at 
