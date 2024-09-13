# Group gr2457 repository 
 
[open in Eclipse Che](https://che.stud.ntnu.no/#https://gitlab.stud.idi.ntnu.no/it1901/groups-2024/gr2457/gr2457)


# Project: TeamSchedule

Develop the application TeamSchedule. An application that lets users share when they are available and automatically creates calendar events when all the group members are available

## Features
- `Create New Calendar Service`: 
    - Selection of calendar size: `week`, `month`, `semester`.
    - Reqiurements for calendar event to be created:
        - Meetings per week
        - Hours per meeting
        - Minumum requirement for avaialable group members
- Share Calendar
- Fill in available times in the calendar GUI
- A GUI for the calendar with color-coded availablity indicators
- Automatic generation of calendar events for Apple and Google
- A `Send calendar service` that sends the events to each group member

## Git Conventions

Follow [conventional commit cheat sheet](https://www.conventionalcommits.org/en/v1.0.0/)



## Project Build

- Single module JavaFX project witn Maven 3.9.9.
- Styling and formating: [Google Java Format](https://android.googlesource.com/platform/external/google-java-format/+/a221d169c2f0097df4a7859790cb53f6d40a84cf/README.md)
    Enforces a coherent style according to Google’s Java style guide. Does not preform static analysis.
- Linting and error detection: [SonarLint](https://www.sonarsource.com/products/sonarlint/)
    for detecting bugs, code smells, and security vulnerabilities in real-time as you write code. It performs static analysis and highlights issues like bad practices, potential bugs, and violations of code quality rules.
- Collection of information and coverage of tests: [Jacoco](https://www.jacoco.org)
- [Conventional Commits](https://www.conventionalcommits.org/en/v1.0.0/) plugin: To enforce conventional commit style and formatting

