# TeamScheduler Project

TeamScheduler is a calendar and scheduling system built in Java, featuring a layered architecture that combines backend, persistence, and user interface.
The project allows users to create, modify, and manage events through a REST API (Spring Boot) and a JavaFX-based GUI.
The architecture follows a clear modular structure (domain, persistence, UI, REST API, server), with testing and quality assurance integrated via JUnit, Mockito, Checkstyle, PMD, SpotBugs, and JaCoCo.

Key features:

Create, edit, and delete events

JavaFX interface for intuitive interaction

REST API for external communication and CRUD operations

Persistence layer with JSON (Jackson) for data storage

[Open in Eclipse Che](https://che.stud.ntnu.no/#https://gitlab.stud.idi.ntnu.no/it1901/groups-2024/gr2457/gr2457?new)

---

## Requirements

### Prerequisites
To build and run this project, ensure you have the following installed:

- **Java**: OpenJDK 21 or higher
- **Maven**: Version 3.9 or higher

**Additional Notes**: 
- _Maven version is automatically set via `Maven Wrapper Plugin` (see [plugins section](#maven-plugins))_
- By viewing this readme in an IDE (i.e. Intellij) you can run the `Bash` Commands below directly from _this_ file.

## Installation and Running

### Building
The project builds with tests enabled by default. Include `clean` flag to ensure that the project is built correctly.

To build the project with test:

```Bash
cd teamscheduler
mvn clean install
```
If this shouldn't work when running you can run 

```Bash
cd teamscheduler
mvn package
```


- To build the project with tests disabled, run:
```Bash
cd teamscheduler
mvn clean install -DskipTests=false
```
### Running
To run the application locally, follow instruction above, then start by running the server, by either starting the running `ServerApplication` in your IDE, or:
```Bash
cd server
mvn spring-boot:run
```
You can view the server in browser at: http://localhost:8080/api/events

Once the server is running, run `cd ..` back to `teamscheduler`, then enter the following command to run TeamScheduler: 
```Bash
cd teamscheduler-ui
mvn javafx:run
```

exit by terminating via OS or enter `ctrl + c` in your terminal

## Using testing & build consistency tools

The following Maven commands are configured to support various tasks in this project. Run these commands from the `teamscheduler` directory.

These commands are configured to support a consistent development workflow, ensuring code quality through testing and static analysis. Use the appropriate commands as needed during development and before committing changes.

### Testing

- **Run Tests**: Executes all tests in the project using the Maven Surefire Plugin.
  ```bash
  cd teamscheduler
  mvn test
  ```

### Static Code Analysis

- **Checkstyle**: Runs Checkstyle analysis to enforce coding standards. Configured with Google’s style guide.
  ```bash
  cd teamscheduler
  mvn checkstyle:check
  ```

- **PMD**: Runs PMD analysis to find common code issues like unused variables or empty catch blocks.
  ```bash
  cd teamscheduler
  mvn pmd:check
  ```

- **SpotBugs**: Runs SpotBugs for static analysis to identify potential bugs in the code.
  ```bash
  cd teamscheduler
  mvn spotbugs:check
  ```

### Code Coverage

- **Generate Jacoco Coverage Report**: Runs tests and generates a code coverage report using JaCoCo.
  ```bash
  cd teamscheduler
  mvn test jacoco:report
  ```

### Enforce Build Rules

- **Run Enforcer Rules**: Checks for Java version compatibility and dependency convergence.
  ```bash
  cd teamscheduler
  mvn enforcer:enforce
  ```

### Maven Wrapper

- **Using the Maven Wrapper**: To ensure that everyone uses the correct Maven version specified in the project, use the Maven Wrapper script:
  ```bash
  cd teamscheduler
  ./mvnw clean install
  ```
---

## Key Dependencies and Tools

### Java
- **Java version**: OpenJDK 21

### JavaFX
- **JavaFX version**: 21
  - Used for building the user interface of the application.

### Persistence
- **Jackson version**: 2.17.2
  - Used for JSON serialization/deserialization in the persistence layer.

### Spring Boot
- **Spring Boot Framework version**: 6.1.14
- **Spring Boot Starter version**: 3.3.5
  - Provides core server functionalities and dependency management.

### Testing Frameworks
- **JUnit version**: 5.11.2
  - Used for unit testing the application.
- **Mockito version**: 5.14.1
  - Used for mocking during testing.

### Maven Plugins

- **Maven Compiler Plugin**: 3.8.1
  - Ensures that the project is compiled with Java 21.

- **JavaFX Maven Plugin**: 0.0.8
  - Simplifies the execution of JavaFX applications within Maven.

- **Jacoco Maven Plugin**: 0.8.12
  - Used for code coverage during tests.

- **SpotBugs Maven Plugin**: 4.4.2.2
  - A static analysis tool used to find bugs in Java code.

- **PMD Maven Plugin**: 3.26.0
  - Used for source code analysis (e.g., unused variables, empty catch blocks).

- **Maven Enforcer Plugin**: 3.5.0
  - Enforces build rules, such as Java version compatibility and dependency convergence.

- **Checkstyle Maven Plugin**: 3.6.0
  - Ensures adherence to code style guidelines.

- **Maven Surefire Plugin**: 3.5.2
  - Used to execute unit tests within Maven.

- **Maven Toolchains Plugin**: 3.2.0
  - Ensures the project uses the specified JDK version across environments.

- **Maven Wrapper Plugin**: 3.2.0
  - Generates the Maven Wrapper, allowing the project to enforce a specific Maven version across all contributors.
---

## Folder Structure and Project Setup

The project is contained within the `teamscheduler` directory inside the repository. This folder includes all the source code, resources, and configuration files necessary for building and running the application.


- `src/main`: Contains the main source code for the application.
  - `java/teamscheduler/[module-name]/[package-name]`: Java source files.
  - `resources/`: Resources like FXML files, icons, etc.

- `src/test`: Contains the test source code.
  - `java/teamscheduler/[module-name]/[package-name]`: Test classes using JUnit and Mockito.

- `pom.xml`: Maven configuration file with project dependencies and build plugins.
- `mvnw`: A wrapper script that allows you to run Maven commands without requiring Maven to be installed on your system. Ensures that the correct version of Maven regardless of the local environment.


### Folder Structure:
For further details about the architecture, see [Layered Architecture Overview](#layered-architecture-overview) later in this document, or see [Architecture Documentation](./teamscheduler/architecture.md) section in the teamscheduler directory.


---

## Layered Architecture Overview

The TeamScheduler application follows a multi-module Maven structure with distinct layers to enhance modularity. Each layer serves a specific purpose, maintaining separation between the business logic, data persistence, user interface, and external API communication.

1. **Domain Layer (Domain Logic)**

   The `domain` module encapsulates core business logic and models. It is independent of the UI, persistence, and server logic, providing reusable services for other layers.

  - **SchedulerManager.java**: Manages the state of events and coordinates interactions between services. This class acts as an entry point for business logic and is used by the UI and persistence layers to handle event-related actions.
  - **SchedulerService.java**: Defines scheduling-related operations, like adding, removing, and loading events.
  - **StorageService.java**: Interface for saving and loading event data, abstracting persistence details.
  - **Event.java**: Represents the core model (event), with attributes such as name, time, and location.

2. **Persistence Layer (Data Storage)**

   The `persistence` module manages data storage and retrieval, using Jackson for JSON serialization/deserialization. It operates independently, connecting to the core domain through the `StorageService` interface.

  - **StorageHandler.java**: Implements `StorageService`, handling file-based storage operations using Jackson to serialize and deserialize `Event` objects.
  - **EventMapper.java**: Maps between the `Event` model and JSON format, ensuring accurate data representation in storage.

3. **UI Layer (User Interface)**

   The `ui` module provides a JavaFX-based interface for user interactions. It interacts with the `domain` layer to perform operations through `SchedulerManager`.

  - **TeamSchedulerApp.java**: The main entry point for the JavaFX application, managing the UI lifecycle.
  - **TeamSchedulerController.java**: Handles user interactions within the UI, such as adding and removing events. The controller communicates with `SchedulerManager` to perform business operations and uses `EventAPIClient` to synchronize data with the server.

4. **REST API Layer (External API Communication)**

   The `restapi` module provides client-side functionality to interact with the server. It uses HTTP to perform CRUD operations on `Event` objects by sending requests to the backend.

  - **EventAPIClient.java**: Manages API requests for event data, allowing the UI layer to fetch, add, delete, and update events on the server.

5. **Server Layer (Backend Services)**

   The `server` module contains the backend services and configurations, implementing REST endpoints to manage event data. It communicates with the domain layer through `SchedulerManager`.

  - **ServerApplication.java**: The main entry point for the backend server, configured with Spring Boot.
  - **EventController.java**: Exposes REST endpoints for handling event-related operations, allowing CRUD access to `Event` data.
  - **EventService.java**: Provides business logic for server-side event management and coordinates data access with the persistence layer.

### Interaction Between Layers

1. The **UI layer** leverages `SchedulerManager` from the **domain layer** for business logic and synchronizes data with the server through `EventAPIClient`.
2. The **persistence layer** implements data storage functionality accessed via `StorageService` in the **domain layer**.
3. The **REST API layer** provides client methods for the UI to communicate with the **server layer**, allowing for remote event management.
4. The **server layer** provides the RESTful backend, interacting with `SchedulerManager` to fetch or update data as needed.

