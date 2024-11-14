The decision to not focus heavily on tests for the EventAPIClient and the restapi module was based on several factors:

Minimal Complexity: The EventAPIClient is a simple utility for interacting with the server's REST API, primarily involving basic CRUD operations and minimal business logic. Extensive testing of these interactions seemed unnecessary.

Mocking for External Dependencies: The class relies on external dependencies like HttpClient and EventMapper, which can be easily mocked in tests, reducing the need for integration tests.

Modular Testing Approach: We prioritized higher-level tests for server functionality, leaving client-side HTTP interactions to be tested with mocks, ensuring sufficient coverage without redundant low-level tests.

Separation of Concerns: The server-side logic is handled by the server module, where testing responsibility lies, while the client-side functionality is tested in isolation using mocks.

In essence, the simplicity of the EventAPIClient and its reliance on mockable components made extensive testing unnecessary.