# Documentation of Work Habits, Workflow, and Code Quality

In our project, we have established clear work habits and workflows to ensure high-quality code and effective collaboration among team members. This section documents our approaches to testing, tools used for code quality checks, and settings related to these tools.

## Work Habits and Workflow

- Agile Methodology: We adopted an Agile approach to project management, emphasizing iterative development and regular feedback. We created user stories to define tasks and establish clear objectives for each development cycle.

- Pair Programming: We practiced pair programming, where two team members collaborate on the same task. This approach facilitated knowledge sharing, immediate code reviews, and enhanced problem-solving. We rotated pairs frequently to ensure that all members gained exposure to different aspects of the project.

- Git Workflow: We employed a structured Git workflow to manage our codebase effectively. This included:

  - Branching Strategy: Each feature, bug fix, or task was developed in its own branch (feature branches). This allowed us to work on multiple tasks concurrently without disrupting the main codebase. The naming convention for branches followed a pattern where each branch was named after the issue that was being resolved.

  - Merge Requests: Before merging changes into the developer branch, we required a merge request (MR) to facilitate code reviews. This process ensured that code was reviewed for quality and adherence to standards before being integrated into the main codebase. This was also applied when merging developer to the master branch, when a milestone was reached.

  - Commit Messages: We adopted a standard format for commit messages, which included a brief description of the change and, where applicable, references to associated issues. This practice improved our project's traceability and understanding of the development history.

- Issue Tracking: We used GitLab’s issue tracking to create tasks corresponding to user stories, bugs and other to-do items. Each issue was assigned to a specific team member responsible for its completion, and we utilized milestones to track progress toward project goals. The issues were also broken down into tasks for easier tracking of progress and overview of the work done.

## Code Quality Approaches

- Code Reviews: Regular code reviews were conducted for every merge request. This practice allowed team members to provide constructive feedback, share knowledge, and maintain a high standard of code quality.

- Testing: We prioritized writing unit tests for all critical components of our application. Our testing strategy included:

  - JUnit: We used JUnit as our primary testing framework for Java applications. This enabled us to write and run unit tests efficiently.

  - Test Coverage: We aimed for a reasonable test coverage percentage, monitored through JaCoCo to ensure that our tests covered a significant portion of the codebase.

- Continuous Integration: We set up a continuous integration (CI) pipeline in GitLab to automate the building and testing of our application. Each commit triggered the CI pipeline to run tests and check for code quality issues before merging changes.

## Tools for Code Quality Checks

- Checkstyle: We integrated Checkstyle to ensure that our code adheres to established coding standards. We configured it to enforce naming conventions, formatting rules, and other best practices to enhance readability and maintainability.
  Checkstyle is implemented in [checkstyle.xml](....\team-scheduler\checkstyle.xml)

- SpotBugs: We utilized SpotBugs for static code analysis to identify potential bugs and security vulnerabilities in our code. This tool helped us catch issues early in the development process. Spotbugs is implemented in [pom.xml](....\team-scheduler\pom.xml)

## In Summary

By establishing these work habits and utilizing effective tools, we have fostered a collaborative environment that emphasizes code quality and continuous improvement. Our use of Agile development and Scrum practices has enhanced our ability to adapt to changing requirements and maintain a clear focus on delivering value through iterative progress. We are committed to maintaining high standards throughout the project and believe that these practices will lead to a more robust and maintainable codebase.
