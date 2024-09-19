## Git Style and Rules

We follow the Conventional Commits style guide.
Follow [conventional commit cheat sheet](https://www.conventionalcommits.org/en/v1.0.0/)

### Git rules:

- Never work directly in the main (master) branch.
- When starting a new change, create a branch from the latest stable version.
- Additionally, each branch should be limited to one task, making the code easier to review and test.
- Thus, you should aim for several, frequent commits, rather than a few large and unmanageable commits.

### Conventional Commit examples

These examples follow the format:
type(scope): description where:
type describes the type of change.

    scope is optional and represents the area of the code affected.
    description is a brief summary of the change.

#### 1. feat (for new features):

`feat: add user login functionality`
`feat(profile): allow users to update profile picture`

#### 2. fix (for bug fixes):

`fix: correct typo in landing page`
`fix(api): resolve issue with incorrect user data fetching`

#### 3. docs (for documentation changes):

`docs: update README with installation instructions`
`docs(api): add JSDoc comments for API functions`

#### 4. style (for code formatting changes, no logic):

`style: format code using Prettier`
`style: fix ESLint warnings`

#### 5. refactor (for code changes that neither fix a bug nor add a feature):

`refactor: improve component structure for better readability`
`refactor(api): restructure API routes`

#### 6. perf (for performance improvements):

`perf: optimize image loading times`
`perf(api): improve database query efficiency`

#### 7. test (for adding or updating tests):

`test: add unit tests for user service`
`test(auth): mock API calls in authentication tests`

#### 8. build (for changes that affect the build system):

`build: upgrade to Node 16`
`build(deps): add eslint-plugin-react`

#### 9. ci (for CI/CD related changes):

`ci: add GitHub Actions workflow for testing`
`ci: fix CircleCI config for deployment`
`ci: update Travis config to use Node 16`

#### 10. chore (for other non-code changes):

`chore: update dependencies to latest versions`
`chore: remove unused packages`
`chore: clean up legacy code`

#### 11. revert (for reverting a previous commit):

`revert: feat(auth): implement JWT-based authentication`
