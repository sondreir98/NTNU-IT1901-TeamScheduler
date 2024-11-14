# Teamscheduler REST Documentation

This documentation describes the TeamScheduler backend service, built with Spring Boot. The service provides a REST API to manage team events, supporting CRUD operations for event creation, retrieval, updating, and deletion.

## Project Structure

The main components of the server module include:

- Config: Contains configuration classes (e.g., AppConfig) that set up application-wide dependencies.
- Controllers: Provides REST endpoints through controllers such as EventController.
- Services: Contains business logic for handling requests (e.g., EventService).
- Resources: Includes configuration files such as application.properties.

The entry point of the application is ServerApplication, which starts the Spring Boot service.

## Dependencies

The service utilizes several dependencies, configured in the pom.xml file:

- Sprint Boot: Framework for application setup and dependency injection.
- Spring Boot Starter Web: For building RESTful web services.
- Spring Boot Starter Actuator: For application monitoring.
- OpenAPI (Swagger): For API documentation generation.
- JUnit and Mockito: For testing.

## Configuration

The application runs on port 8080 as configured in application.properties:

`server.port=8080`

It's important to ensure that any services or applications interfacing with this service are configured to connect to this port.

## REST API Documentation

The TeamScheduler service exposes the following REST API endpoints under `api/events`.

1. Get All Events

- URL: `/api/events`
- Method: `GET`
- Query Parameters:

  - `location` (optional): Filter events by location.
  - `startDate` (optional): Filter events by start date.
  - `sort` (optional): Sort results by a specified field.

- Response: Returns a list of all events, optionally filtered by query parameters.

2. Get Event By ID

- URL: `/api/events/{id}`
- Method: `GET`
- Path Variable:
  - `id`: ID of the event to retrieve
- Response: Return the event object if fond, otherwise, returns a 404 error.

3. Add New Event

- URL: `/api/events`
- Method: `POST`
- Request Body: JSON object of the event to be created.
- Response: Returns the created event object.

4. Update Event

- URL: `/api/events/{id}`
- Method: `PUT`
- Path Variable:
  - `id`: ID of the event to update.
- Request Body: JSON object containing updated event details.
- Response: Returns the updated event object.

5. Remove Event By ID

- URL: `/api/events/{id}`
- Method: `DELETE`
- Path Variable:
  - `id`: ID of the event to delete.
- Response: No content; returns HTTP status `204` if successful.

6. Clear All Events

- URL: `/api/events`
- Method: `DELETE`
- Response: Clears all events; returns HTTP status `204` if successful.

7. Save Events to File

- URL: `/api/events/save`
- Method: `POST`
- Response: Saves all events to file; returns HTTP status `200` if successful.

8. Load Events from File

- URL: `/api/events/load`
- Method: `POST`
- Response: Loads events from file; returns HTTP status `200` if successful.

## Running the service

Go into ServerApplication and run it.
`\teamscheduler\server\src\main\java\org\jesobi\teamscheduler\server\ServerApplication.java`
`
