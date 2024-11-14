## Project Architecture Overview

Our project architecture is designed with a focus on modularity, clean code, and separation of concerns. Below, we present an overview of the class and package structure, including detailed diagrams that illustrate the various dependencies and relationships within the project.

### Class Diagram

The class diagram provides a high-level view of the main components and their interactions within the TeamScheduler application. It shows the core classes, their relationships, and key methods that drive the application's functionality. This includes interactions between the `SchedulerManager`, `StorageHandler`, `EventMapper`, and UI components, which allow the application to manage and display event data.

![Class Diagram](../diagrams/img/class-diagram.png)

### Package Diagram

The package diagram illustrates the modular structure of the application, showing the logical grouping of classes into packages based on their responsibilities. This structure ensures that each module has a distinct role and minimizes dependencies between modules, fostering a clean and maintainable architecture. Key packages include `ui` for user interface components, `domain` for core business logic, and `persistence` for data storage handling.

![Package Diagram](../diagrams/img/package-diagram.png)

---

### Dependencies Overview

The dependencies in this project are organized around the core principles of separation of concerns and dependency inversion, ensuring that each module is isolated to its role:

- **UI Layer**: Responsible for presenting information to the user and handling interactions, this layer interacts with the core logic through interfaces in the `domain` package.
- **Domain Layer**: Contains the core business logic, models, and interfaces (`SchedulerService` and `StorageService`). This layer is designed to be independent of any specific storage or UI implementations.
- **Persistence Layer**: Manages data storage and retrieval using JSON files. The `StorageHandler` uses the `EventMapper` to handle JSON serialization and deserialization of `Event` objects.

Each module depends only on the interfaces it requires from other modules, allowing easy replacement or updating of components without disrupting the core functionality.

---

## User Stories

The following user stories describe key functionalities available to users within the TeamScheduler application. Each story is represented by a sequence diagram that visually captures the interactions between components during the execution of the feature.

1. **Loading Events from a File**
    - *Description*: The user selects a file containing event data, which is then loaded into the application. This allows users to import external event information.
    - ![User Story - Load from File](../diagrams/img/user-story-load-from-file.png)

2. **Creating a New Event**
    - *Description*: The user inputs event details in the UI and saves the new event, which is processed by the application and added to the session.
    - ![User Story - New Event](../diagrams/img/user-story-new-event.png)

3. **Refreshing Events from the Server**
    - *Description*: The user clicks "refresh" to update the local event list with the latest events from the server. This ensures the user has the most current data.
    - ![User Story - Refresh](../diagrams/img/user-story-refresh.png)

4. **Saving Events to a File**
    - *Description*: The user selects a file location to save the current events. This action exports the event data, enabling users to retain records for future reference.
    - ![User Story - Save Events](../diagrams/img/user-story-save-events.png)

Each user story captures a core interaction that contributes to the user’s experience, demonstrating the modular and interaction-focused design of the TeamScheduler application.
