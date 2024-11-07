# TeamScheduler Project

[Open in Eclipse Che](https://che.stud.ntnu.no/#https://gitlab.stud.idi.ntnu.no/it1901/groups-2024/gr2457/gr2457?new)

---

## Requirements

### Prerequisites
To build and run this project, ensure you have the following installed:

- **Java**: OpenJDK 21 or higher
- **Maven**: Version 3.9 or higher

**Note**: _Maven version is automatically set via `Maven Wrapper Plugin` (see plugins section)_

## Installation and Running

### Building
The project builds with tests enabled by default. Include `clean` flag to ensure that the project is built correctly.

To build the project with test:

```Bash
cd teamscheduler
mvn clean install
```

- To build the project with tests disabled, run:
```Bash
cd teamscheduler
mvn clean install -DskipTests=false
```
### Running
To run the application locally, follow instruction above, then:
```Bash
cd teamscheduler-ui
mvn javafx:run
```

exit by terminating via OS or enter `ctrl + c` in your terminal

## Using testing & build consitency tools

The following Maven commands are configured to support various tasks in this project. Run these commands from the `teamscheduler` directory.

These commands are configured to support a consistent development workflow, ensuring code quality through testing and static analysis. Use the appropriate commands as needed during development and before committing changes.

### Testing

- **Run Tests**: Executes all tests in the project using the Maven Surefire Plugin.
  ```bash
  mvn test
  ```

### Static Code Analysis

- **Checkstyle**: Runs Checkstyle analysis to enforce coding standards. Configured with Google’s style guide.
  ```bash
  mvn checkstyle:check
  ```

- **PMD**: Runs PMD analysis to find common code issues like unused variables or empty catch blocks.
  ```bash
  mvn pmd:check
  ```

- **SpotBugs**: Runs SpotBugs for static analysis to identify potential bugs in the code.
  ```bash
  mvn spotbugs:check
  ```

### Code Coverage

- **Generate Jacoco Coverage Report**: Runs tests and generates a code coverage report using JaCoCo.
  ```bash
  mvn test jacoco:report
  ```

### Enforce Build Rules

- **Run Enforcer Rules**: Checks for Java version compatibility and dependency convergence.
  ```bash
  mvn enforcer:enforce
  ```

### Maven Wrapper

- **Using the Maven Wrapper**: To ensure that everyone uses the correct Maven version specified in the project, use the Maven Wrapper script:
  ```bash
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
- **Jackson**: Used for JSON serialization/deserialization in the persistence layer.
-

### Testing Frameworks
- **JUnit version**: 5.11.2
  - Used for unit testing the application.
- **Mockito version**: 5.14.1
  - Used for mocking during testing.

### Maven Plugins
- **Maven Compiler Plugin**: 3.8.1
  - Ensures that the project is compiled with Java 17.

- **JavaFX Maven Plugin**: 0.0.8
  - Simplifies the execution of JavaFX applications within Maven.

- **Jacoco Maven Plugin**: 0.8.12
  - Used for code coverage during tests.

- **SpotBugs Maven Plugin**: 4.4.2.2
  - A static analysis tool used to find bugs in Java code.

- **PMD Maven Plugin**: 3.14.0
  - Used for source code analysis (e.g., unused variables, empty catch blocks).

- **Maven Toolchains Plugin**: 3.2.0
  - Used for configuring specific JDK versions or other tools for the build environment, ensuring consistent tool versions across different environments.


- **Maven Wrapper Plugin**: 3.2.0
  - Used to generate the Maven Wrapper, allowing the project to enforce a specific Maven version across all contributors, ensuring build consistency regardless of the local Maven installation.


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

```
teamscheduler/
├── team-scheduler-domain/
│   ├── pom.xml <-- UI-module's pom
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/teamscheduler
│   │   │   │   └── domain/
│   │   │   │       ├── managers/
│   │   │   │       │   └── SchedulerManager.java
│   │   │   │       ├── models/
│   │   │   │       │   └── Event.java
│   │   │   │       ├── services/
│   │   │   │       │   ├── SchedulerService.java
│   │   │   │       │   └── StorageService.java
│   │   └── test/
│   │       └── java/teamscheduler
│   │           └── domain/
├── team-scheduler-persistence/
│   ├── events.json
│   ├── pom.xml <-- persistence-module's pom
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/teamscheduler
│   │   │   │   └── persistence/
│   │   │   │       ├── implementations/
│   │   │   │       │   └── StorageHandler.java
│   │   │   │       └── mappers/
│   │   │   │           └── EventMapper.java
│   │   └── test/
│   │       └── java/teamscheduler
│   │           └── persistence/
│   │               ├── implementations/
│   │               │   └── StorageHandlerTest.java
│   │               └── mappers/
│   │                   └── EventMapperTest.java
├── team-scheduler-ui/
│   ├── pom.xml <-- UI-module's pom
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/teamscheduler
│   │   │   │   └── ui/
│   │   │   │       ├── application/
│   │   │   │       │   └── TeamSchedulerApp.java
│   │   │   │       └── controllers/
│   │   │   │           ├── AboutController.java
│   │   │   │           └── TeamSchedulerController.java
│   │   └── test/
│   │       └── java/teamscheduler
│   │           └── ui/
│   │               ├── application/
│   │               │   └── TeamSchedulerAppTest.java
│   │               └── controllers/
│   │                   ├── AboutControllerTest.java
│   │                   └── TeamSchedulerControllerTest.java
├── pom.xml <-- Parent Pom responsible for DependencyManagement and PluginManagement
└── mvnw <-- Ensures appropriate maven version
```


---

## Layered Architecture Overview

The TeamScheduler application follows a multi-module Maven structure with clearly defined layers for better modularity. Each layer has its own purpose:

1. **Domain Layer (Domain Logic)**

The domain module encapsulates the essential business logic and models of the application. It is independent of any UI or persistence logic, providing reusable services that are leveraged by the other layers.

- SchedulerManager.java: Acts as the entry point for the UI and persistence layers to interact with the business logic. It orchestrates calls to the SchedulerService and StorageService.
- SchedulerService.java: Handles scheduling-related logic, such as finding available times in multiple calendars.
- StorageService.java: Provides an interface for saving and loading event-related data, abstracting away persistence specifics.
- Event.java: Represents the core model of the application (an event with properties like name, time, and description).

2. **Persistence Layer (Data Storage)**

The persistence module handles all aspects of saving and loading data, using Jackson for JSON serialization/deserialization. This layer communicates with the core layer through the StorageService in the core.

- StorageHandler.java: Implements the core's StorageService and uses Jackson for reading and writing events to/from JSON files.
- EventMapper.java: Maps between the Event model and JSON, ensuring that the data is correctly serialized and deserialized.

3. **UI Layer (User Interface)**

The ui module is responsible for the JavaFX-based user interface. It interacts with the core layer through SchedulerManager to perform business operations.

- TeamSchedulerApp.java: The main entry point for the JavaFX application.
- Controllers: Handle the interaction between the UI and the business logic. The controllers communicate with SchedulerManager to perform tasks such as creating events or loading existing ones.

Interaction Between Layers

1. The UI layer uses the SchedulerManager from the core layer to access the application's logic and handle user actions.
2. The persistence layer implements the storage functionality, which is accessed through the StorageService interface provided by the core layer.
3. This clear separation allows for easier maintenance, testing, and potential future enhancements. However, we still use Jackson Annotations in the core/models, among other things, so some classes from different modules are still tightly coupled.
