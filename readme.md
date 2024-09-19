# TeamScheduler

[Open in Eclipse Che](https://che.stud.ntnu.no/#https://gitlab.stud.idi.ntnu.no/it1901/groups-2024/gr2457/gr2457)

## Project Description

TeamScheduler is a calendar management application that allows users to manage their personal calendars, plan events ahead of time, and coordinate schedules with other users. The application aims to simplify event planning and avoid scheduling conflicts by providing a clear and user-friendly interface.

## Key Features

1. **Manage Personal Calendar:**

   - View, add, update, or delete personal events.
   - Set notifications for upcoming events.
   - View calendar overview for day, week, or month.

2. **Plan Events Ahead:**

   - Add detailed event information including date, time, description, and location.
   - View available time slots to avoid double-booking.
   - Set and manage recurring events.

3. **Coordinate with Others:**
   - View shared calendars from other users (with permission).
   - Check availability for scheduling meetings or events.
   - Manage permissions for who can view your calendar.

## Project Build

- Single module JavaFX project witn Maven 3.9.9.
- Styling and formating: [Google Java Format](https://android.googlesource.com/platform/external/google-java-format/+/a221d169c2f0097df4a7859790cb53f6d40a84cf/README.md)
  Enforces a coherent style according to Google’s Java style guide. Does not preform static analysis.
- Linting and error detection: [SonarLint](https://www.sonarsource.com/products/sonarlint/)
  for detecting bugs, code smells, and security vulnerabilities in real-time as you write code. It performs static analysis and highlights issues like bad practices, potential bugs, and violations of code quality rules.
- Collection of information and coverage of tests: [Jacoco](https://www.jacoco.org)
- [Conventional Commits](https://www.conventionalcommits.org/en/v1.0.0/) plugin: To enforce conventional commit style and formatting
