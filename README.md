# DummyAPI Rest Assured Automation Test

## Project Overview

This project demonstrates API automation testing using Java, Rest Assured, and JUnit 5 for the [DummyAPI](https://dummyapi.io/). It follows clean code principles and uses a simple pattern for API calls and reusable assertion helpers.

## Tools, Frameworks & Versions

| Tool/Framework           | Version                | Purpose                      |
| ------------------------ | ---------------------- | ---------------------------- |
| Java JDK                 | 11+                    | Language/runtime             |
| Maven                    | 3.6+ (tested: 3.8/3.9) | Build, dependency management |
| Rest Assured             | 5.3.0                  | API automation framework     |
| JUnit Jupiter (JUnit 5)  | 5.9.3                  | Test framework               |
| Maven Surefire Plugin    | 3.0.0-M7               | Test execution               |
| JSON Path (Rest Assured) | 5.3.0                  | JSON parsing in tests        |

## Setup Instructions

1. **Install Java (JDK 11 or newer)**
   - Download [OpenJDK](https://adoptium.net/) or [Oracle JDK](https://www.oracle.com/java/technologies/downloads/).
   - Verify installation:
     ```bash
     java -version
     # Should show version 11 or newer
     ```
2. **Install Maven (3.6 or newer recommended)**
   - Download [Maven](https://maven.apache.org/download.cgi).
   - Verify installation:
     ```bash
     mvn -version
     # Should show Maven version 3.6 or newer
     ```
3. **Clone or copy this repository**
   - Place all files in a directory, e.g. `Java-API-Automation-Test-DummyAPI`
4. **(Optional) Update app-id**
   - The tests use the app-id `6112dc7c3f812e0d9b6679dd` (see `DummyApiTests.java`). If you have a different app-id, update the constant in the test class.

## Setup Instructions

1. **Install Java**
   - Download and install [OpenJDK](https://adoptium.net/) or [Oracle JDK](https://www.oracle.com/java/technologies/downloads/).
   - Verify installation:
     ```bash
     java -version
     ```
2. **Install Maven**
   - Download and install [Maven](https://maven.apache.org/download.cgi).
   - Verify installation:
     ```bash
     mvn -version
     ```
3. **Clone or copy this repository**
   - Place all files in a directory, e.g. `Java-API-Automation-Test-DummyAPI`
4. **(Optional) Update app-id**
   - The tests use the app-id `6112dc7c3f812e0d9b6679dd` (see `DummyApiTests.java`). If you have a different app-id, update the constant in the test class.

## How to Run the Tests

1. Open a terminal and navigate to the project root:
   ```bash
   cd /path/to/Java-API-Automation-Test-DummyAPI
   ```
2. Run the test suite using Maven:
   ```bash
   mvn test
   ```

## Example Output

```
[INFO] Results:
[INFO] 
[INFO] Tests run: 4, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] BUILD SUCCESS
```

## Test Run Output

<p align="left">
<img style="width: 90%;" src="https://github.com/QuertyCube/Java-API-Automation-Test-DummyAPI/blob/main/image/Result.png?raw=true">
</p>

## Project Structure

- `pom.xml` — Maven configuration (dependencies: Rest Assured, JUnit 5)
- `src/test/java/com/example/dummyapi/DummyApiTests.java` — Main test class
- `src/test/java/com/example/dummyapi/client/ApiClient.java` — For API calls
- `src/test/java/com/example/dummyapi/TestUtils.java` — Reusable assertion helpers

## Key Features

- Validates response status, data types, and paging
- Asserts all items in returned lists
- Negative test for missing app-id
- Clean code, reusable helpers, and simple design pattern

## Troubleshooting

- If tests fail due to network issues, check your internet connection.
- If you get a 403/401 error, verify your app-id is correct and active.
- For Java/Maven errors, ensure both are installed and on your PATH.
