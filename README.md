# Lab: JSON Data Validation & Serialization

**Goal:** Read a JSON array of users, validate them, and write two outputs:
- `valid.json` — users with valid email and age >= 18
- `errors.json` — users that failed validation (preserving original fields)

## What you will practice
- JSON parsing and serialization (Jackson)
- Basic validation (regex for email; numeric checks for age)
- Collections and filtering
- File I/O and clean separation of concerns

## How to work in the Lab
- Open `src/test/java/com/example/jsonlab/UserJsonProcessorTest.java`
- Click **Test** to run the tests and track your progress.
- Optional: open `Application.java` and click **Run** to try the pipeline manually.

## Tasks (high-level)
1) Implement `UserValidator` (email + age).
2) Implement `UserJsonProcessor`:
   - `readUsers(Path input)` — parse JSON array to `List<User>`
   - `splitValidInvalid(...)` — produce two lists
   - `writeUsers(List<User>, Path output)` — write JSON array
3) Make the tests pass.

> Do not rename packages or classes.