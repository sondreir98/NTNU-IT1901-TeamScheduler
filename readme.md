# TeamScheduler

[Open in Eclipse Che](https://che.stud.ntnu.no/#https://gitlab.stud.idi.ntnu.no/it1901/groups-2024/gr2457/gr2457?new)

---

# TeamScheduler Project

## Folder Structure and Project Setup

The project is contained within the `teamscheduler` directory inside the repository. This folder includes all the source code, resources, and configuration files necessary for building and running the application.


### Folder Structure:
For further details about the architecture, see [Layered Architecture Overview] later in this document.

```
teamscheduler/
├── core/
│   ├── pom.xml
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── core/
│   │   │   │       ├── managers/
│   │   │   │       │   └── SchedulerManager.java
│   │   │   │       ├── models/
│   │   │   │       │   └── Event.java
│   │   │   │       ├── services/
│   │   │   │       │   ├── SchedulerService.java
│   │   │   │       │   └── StorageService.java
│   │   │   │       ├── utils/
│   │   │   │       └── validators/
│   │   └── test/
│   │       └── java/
│   │           └── core/
├── persistence/
│   ├── events.json
│   ├── pom.xml
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── persistence/
│   │   │   │       ├── implementations/
│   │   │   │       │   └── StorageHandler.java
│   │   │   │       └── mappers/
│   │   │   │           └── EventMapper.java
│   │   └── test/
│   │       └── java/
│   │           └── persistence/
│   │               ├── implementations/
│   │               │   └── StorageHandlerTest.java
│   │               └── mappers/
│   │                   └── EventMapperTest.java
├── ui/
│   ├── pom.xml
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── ui/
│   │   │   │       ├── application/
│   │   │   │       │   └── TeamSchedulerApp.java
│   │   │   │       ├── controllers/
│   │   │   │       │   ├── AboutController.java
│   │   │   │       │   └── TeamSchedulerController.java
│   │   │   │       ├── utils/
│   │   │   │       │   └── QuarterHourProvider.java
│   │   │   │       └── validators/
│   │   │   │           └── UiValidator.java
│   │   └── test/
│   │       └── java/
│   │           └── ui/
│   │               ├── application/
│   │               │   └── TeamSchedulerAppTest.java
│   │               └── controllers/
│   │                   ├── AboutControllerTest.java
│   │                   └── TeamSchedulerControllerTest.java
├── pom.xml
└── mvnw

```

- `src/main`: Contains the main source code for the application.
  - `java/`: Java source files.
  - `resources/`: Resources like FXML files, icons, etc.
  
- `src/test`: Contains the test source code.
  - `java/`: Test classes using JUnit and Mockito.

- `pom.xml`: Maven configuration file with project dependencies and build plugins.
- `mvnw`: A wrapper script that allows you to run Maven commands without requiring Maven to be installed on your system. Ensures that the correct version of Maven regardless of the local environment.


## Requirements

### Prerequisites
To build and run this project, ensure you have the following installed:

- **Java**: OpenJDK 17 or higher
- **Maven**: Version 3.8.0 or higher

## Key Dependencies and Tools

### Java
- **Java version**: OpenJDK 17

### JavaFX
- **JavaFX version**: 17.0.12
  - Used for building the user interface of the application.

### Persistence
- **Jackson**: Used for JSON serialization/deserialization in the persistence layer. (Currently also a dependency in the core layer, but this may change as we work on decoupling the layers.)

### Testing Frameworks
- **JUnit version**: 5.10.0
  - Used for unit testing the application.
- **Mockito version**: 5.14.1
  - Used for mocking during testing.

### Maven Plugins
- **Maven Compiler Plugin**: 3.8.1
  - Ensures that the project is compiled with Java 17.

- **JavaFX Maven Plugin**: 0.0.8
  - Simplifies the execution of JavaFX applications within Maven.

- **Jacoco Maven Plugin**: 0.8.7
  - Used for code coverage during tests.

- **SpotBugs Maven Plugin**: 4.4.2.2
  - A static analysis tool used to find bugs in Java code.

- **PMD Maven Plugin**: 3.14.0
  - Used for source code analysis (e.g., unused variables, empty catch blocks).


---

- `team-scheduler/src/main`: Contains the main source code for the application, including Java classes and resources.
  - `java`: Java source files.
  - `resources`: Application resources like FXML files, icons, etc.
- `team-scheduler/src/test`: Contains the test source code.
  - `java`: Test classes using JUnit and Mockito.
- `team-scheduler/pom.xml`: Maven configuration file with project dependencies and build plugins.

## Requirements

### Prerequisites

To build and run this project, ensure you have the following installed:

- **Java:** OpenJDK 11
- **Maven:** Version 3.8.0 or higher

### Key Dependencies and Tools

- **Java**

  - Java version: OpenJDK 11 (target and source for compiling)

- **JavaFX**

  - JavaFX version: 17.0.12
  - JavaFX is used for building the user interface of the application.

- **Testing Frameworks**
  - JUnit version: 5.8.1
  - JUnit is used for unit testing the application.
  - Mockito version: 3.12.4
  - Mockito is used for mocking during testing.

### Plugins

- **Maven Compiler Plugin:** 3.8.0
  - Ensures that the project is compiled with Java 11.
- **JavaFX Maven Plugin:** 0.0.8
  - This plugin simplifies the execution of JavaFX applications within Maven.
- **Jacoco Maven Plugin:** 0.8.7
  - This plugin is used for code coverage during tests.
- **SpotBugs Maven Plugin:** 4.4.2.2
  - SpotBugs is a static analysis tool used to find bugs in Java code.
- **PMD Maven Plugin:** 3.14.0
  - PMD is used for source code analysis and checking for issues such as unused variables, empty catch blocks, etc.
---

## Layered Architecture Overview

The TeamScheduler application follows a multi-module Maven structure with clearly defined layers for better modularity. Each layer has its own purpose:

1. Core Layer (Domain Logic)

The core module encapsulates the essential business logic and models of the application. It is independent of any UI or persistence logic, providing reusable services that are leveraged by the other layers.

    SchedulerManager.java: Acts as the entry point for the UI and persistence layers to interact with the business logic. It orchestrates calls to the SchedulerService and StorageService.
    SchedulerService.java: Handles scheduling-related logic, such as finding available times in multiple calendars.
    StorageService.java: Provides an interface for saving and loading event-related data, abstracting away persistence specifics.
    Event.java: Represents the core model of the application (an event with properties like name, time, and description).
    Validators and Utils: Offer utility functions and validation logic to ensure that business rules are followed.

2. Persistence Layer (Data Storage)

The persistence module handles all aspects of saving and loading data, using Jackson for JSON serialization/deserialization. This layer communicates with the core layer through the StorageService in the core.

    StorageHandler.java: Implements the core's StorageService and uses Jackson for reading and writing events to/from JSON files.
    EventMapper.java: Maps between the Event model and JSON, ensuring that the data is correctly serialized and deserialized.

3. UI Layer (User Interface)

The ui module is responsible for the JavaFX-based user interface. It interacts with the core layer through SchedulerManager to perform business operations.

    TeamSchedulerApp.java: The main entry point for the JavaFX application.
    Controllers: Handle the interaction between the UI and the business logic. The controllers communicate with SchedulerManager to perform tasks such as scheduling events or loading existing ones.
    QuarterHourProvider.java: Utility class for providing quarter-hour time intervals in UI elements.

Interaction Between Layers

    The UI layer uses the SchedulerManager from the core layer to access the application's logic and handle user actions.
    The persistence layer implements the storage functionality, which is accessed through the StorageService interface provided by the core layer.
    This clear separation allows for easier maintenance, testing, and potential future enhancements. However, we still use Jackson Annotations in the core/models, among other things, so some classes from different modules are still tightly coupled.
