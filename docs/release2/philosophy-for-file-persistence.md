## File Format for User Data

The application stores user event data in JSON format, allowing for easy serialization and deserialization of event objects. The JSON structure is based on the `Event` class, which encapsulates the attributes relevant to a scheduled event. The file format is structured as follows:

### JSON Structure

Each event in the JSON file is represented as an object with the following fields:

```json
[
  {
    "eventName": "exampleEvent",
    "startDateTime": "2024-10-13T00:00:00",
    "endDateTime": "2024-10-17T00:00:00",
    "description": null,
    "location": null
  }
]
```

## Field Descriptions

- eventName: A string representing the name of the event. This field is mandatory.
- startDateTime: Using the ISO 8601 standard and representing the start date and time of the event, formatted as `YYYY-MM-DDTHH:MM:SS`. This field is mandatory.
- endDateTime: Using the ISO 8601 standard and representing the start date and time of the event, formatted as `YYYY-MM-DDTHH:MM:SS`. This field is mandatory.
- description: A string providing additional details about the event. This field is optional and can be `null`.
- location: A string indicating where the event will take place. This field is optional and can also be `null`.

Currently the user cannot select neither description nor location, so this will be ´null´ by default. Still, these fields are included since we plan on implementing these features in the future.

This file format allows for easy modification and retrieval of events. Users can save their events in a file (e.g., events.json) and load them later, ensuring data persistence across application sessions.

## Document Metaphor or Implicit Storage?

When considering how to store user data in our application, we evaluated two primary approaches: a document metaphor (desktop-based storage) and implicit storage (in-app storage). Here are the key points of our reflection:

### Document Metaphor

The pros we identified with this method are the following:

- User Control: Users can easily see and manage their saved files, providing a clear understanding of where their data is stored.
- Backup and Sharing: Since events are saved as separate JSON files, users can easily back up, share, or transfer their event data.
- Visibility: Users are aware of their saved events and can navigate to them directly in their file system, leading to a deeper understanding of how the application works for those who are interested in this.

### Implicit Storage (In-App Storage)

The pros we identified with this method were:

- Simplified User Experience: The application could handle all storage operations internally, reducing the need for users to manage files.
- Automatic Management: The application would automatically save and load events, minimizing user intervention and potential data loss.

After careful consideration, we opted for the document metaphor approach for the following reasons:

- User Autonomy: Allowing users to manage their own files gives them greater control over their data, enhancing trust, usability and technical overview.
- Clarity and Transparency: Users can easily see where their event data is stored and understand how to access or modify it.
- Data Portability: Using JSON files allows for easy sharing and collaboration with others, as users can share their event files directly.

In conclusion, we chose the document metaphor solution since this provides a user-friendly interface for managing event data, ensuring that users have both visibility and control over their data.
