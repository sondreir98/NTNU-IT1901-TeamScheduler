# Challenges Faced During the Project

## Challenge 1: Seamless Use of Git for Version Control

- A significant challenge was the effective use of Git for version control, particularly when it came to merging branches and resolving conflicts. As the project progressed, different team members frequently pushed changes to the repository, leading to conflicts when their modifications overlapped or were not synchronized. In some cases, merge conflicts led to loss of work or prolonged debugging sessions to reintegrate features.

## Actions Taken:

- To address these issues, we implemented a branching strategy where each feature or task was developed in its own branch. We agreed to follow a set of best practices for Git usage, including frequent commits, clear commit messages, and regular merges to the main branch. We also dedicated time to pair programming sessions and Git training, which improved our understanding of version control workflows.

## Lessons Learned:

- Through these experiences, we realized that proactive conflict management and adherence to Git best practices are vital for a smooth development process. We learned to appreciate the significance of clear documentation and communication regarding Git workflows, which not only helped us avoid conflicts but also fostered better collaboration and accountability among team members.

## Challenge 2: Version Conflicts and Dependency Management

One of the primary issues we faced was dealing with version conflicts among dependencies. As we integrated various libraries for functionalities like JSON serialization (Jackson), testing (JUnit and Mockito), and static analysis (SpotBugs and PMD), we encountered several cases where incompatible versions of libraries led to build failures. This was particularly evident when some dependencies relied on transitive dependencies that were not compatible with each other, creating a cascade of issues that were difficult to diagnose.

## Approach Taken:

- To address these conflicts, we adopted a systematic approach to dependency management. We utilized the dependency:tree command in Maven to analyze the project's dependencies and identify potential conflicts. This tool allowed us to visualize the hierarchy of dependencies and understand which libraries were pulling in conflicting versions. By explicitly defining compatible versions in our pom.xml, we were able to resolve these issues and ensure a stable build environment.

## Lessons Learned:

1. Proactive Conflict Resolution:

- We learned that dependency conflicts can derail a project if not addressed proactively. Regularly checking for conflicts with tools like dependency:tree can save time and frustration later in the development process.

2. Documentation and Communication:

- Keeping thorough documentation of dependencies and their versions, along with communicating changes to the team, proved essential for maintaining a smooth workflow. This practice allowed all team members to stay informed and aligned on which libraries were in use.

3. Reducing Technical Debt:

- By regularly auditing dependencies, we were able to minimize technical debt and maintain a more secure and efficient project. Removing unnecessary dependencies helped to simplify our codebase and improve build times.
