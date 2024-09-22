# TeamScheduler

[Open in Eclipse Che](https://che.stud.ntnu.no/#https://gitlab.stud.idi.ntnu.no/it1901/groups-2024/gr2457/gr2457/tree/master?devfile=devfile.yaml)

## Folder Structure and Project Setup

The coding project is contained within the `team-scheduler` directory inside the repository. This folder includes all the source code, resources, and configuration files necessary for building and running the application. Here's an overview of the main folders and their purpose:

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
