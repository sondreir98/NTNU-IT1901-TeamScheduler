# Team Scheduler Application - Iteration 2

In this iteration, we have restructured the Team Scheduler application into a modular project architecture. We have also began the process of decoupling these modules. The project now consists of three separate modules: **core**, **persistence**, and **ui**, each with a well-defined purpose and structure. While the project successfully compiles, there are still issues preventing the application from running, which will be addressed in the next iteration.

## Features

- **Modular Architecture**: The project is now divided into three modules:
  - **Core**: Contains the business logic and domain models.
  - **Persistence**: Manages data storage and retrieval.
  - **UI**: Handles the user interface using JavaFX.
- **Refactored Event Management**: Improved separation of concerns by dividing logic across modules.
- **Updated File Structure**: Each module follows a consistent file organization, with subdirectories for services, models, and other components.
- **Enhanced Code Modularity**: Dependency injection is used for better decoupling of components.

## User Stories

The modular architecture refactoring sets the stage for implementing new features and enhancing existing ones. While the primary focus in this iteration was on restructuring, future iterations will revisit the original user stories and address any remaining features.
For details about the original user stories, refer to the [brukerhistorier](brukerhistorier.md).

## Known Issues

- **Application Execution**: Although the project compiles, the application does not currently run due to potential problems with:
  1. **FXML and application logic**: There may be configuration issues or missing components in the UI logic.
  2. **Maven Plugin Configurations**: Problems with the parent or module-specific POM configurations may be affecting the JavaFX setup.

## How to Use

Since the application is not yet running, these steps are based on the expected functionality once the issues are resolved:

- **Create an Event**: Users will be able to enter event details (name, start date, and end date) and add it to the calendar.
- **View Events**: The calendar will display a list of all scheduled events, allowing users to review upcoming activities.
- **Remove Events**: Users will be able to select and remove events from the calendar.
- **Save and Load Calendar**: Future functionality will allow saving the calendar to a file for later use.

---

This outlines current status of the project in iteration 2, setting the stage for the next iteration to address running the application and implementing additional features. Let me know if you need further adjustments!