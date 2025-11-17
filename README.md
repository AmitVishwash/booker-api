# Booker API Test Automation

This project is a REST API automation test suite for the [Restful Booker](https://restful-booker.herokuapp.com/apidoc/index.html) application.  
It uses:

- **Java**
- **Maven**
- **Rest Assured**
- **Cucumber (Gherkin)**
- **TestNG**
- **Extent Reports** for reporting
- **JSON Schema validation** for response structure verification

The suite currently covers:
- **Authentication** (`/auth`)
- **Create Booking** (`/booking`)
- **Update Booking** (`/booking/{bookingId}`)

---

## Project Structure

At a high level:

```
booker-api
├─ .idea/                          # IntelliJ project metadata
├─ .mvn/                           # Maven wrapper files (if used)
├─ logs/                           # Runtime log files (optional)
├─ src/
│  ├─ main/                        # Application source (currently mostly unused for tests)
│  │  └─ ...                       # (place production code here if needed)
│  └─ test/                        # Test source
│     ├─ java/
│     │  └─ com/booker/
│     │     ├─ stepdef/            # Cucumber step definitions
│     │     │  ├─ AuthSteps.java
│     │     │  └─ BookingSteps.java
               └─ UpdateBookingSteps.java            
│     │     └─ testrunner/        # Cucumber + TestNG runner classes
│     │        └─ TestCaseRunner.java
│     └─ resources/
│        ├─ features/              # Gherkin feature files
│        │  ├─ auth.feature
│        │  └─ create-booking.feature
│        ├─ schemas/               # JSON schemas for response validation
│        │  ├─ auth-error-schema.json
│        │  ├─ auth-success-schema.json
│        │  └─ booking-response-schema.json
│        ├─ config.properties      # Environment & credentials configuration
│        ├─ extent.properties      # Extent report configuration
│        ├─ extent-reporter-config.xml
│        └─ log4j2.xml             # Logging configuration
├─ target/                         # Maven build output (generated)
│  ├─ classes/                     # Compiled main classes
│  ├─ test-classes/                # Compiled test classes
│  ├─ generated-sources/
│  ├─ generated-test-sources/
│  └─ surefire-reports/            # TestNG / Surefire reports
│     ├─ Cucumber TestNG Suite/
│     ├─ junitreports/
│     ├─ emailable-report.html
│     ├─ index.html
│     ├─ testng-results.xml
│     └─ ...                       # Other TestNG resources (CSS, JS, images)
├─ test-output/                    # Additional reports (IDE/TestNG/Extent/Cucumber)
│  ├─ cucumber-reports/
│  ├─ SparkReport/
│  └─ ExtentReport.html
├─ pom.xml                         # Maven project descriptor (dependencies, plugins)
├─ testng.xml                      # TestNG suite configuration
├─ .gitignore                      # Git ignore rules
└─ External Libraries (IDE view)   # Maven dependencies, JDK, etc.
```


---

## Key Components

### 1. Feature Files (`src/test/resources/features`)

- **`auth.feature`**  
  Contains scenarios for creating an authentication token, including both positive and negative cases.

- **`create-booking.feature`**  
  Contains scenarios for creating a new booking using a valid authentication token.
- **`update-booking.feature`**  
  Contains scenarios for updating an existing booking using a valid authentication token.

---

### 2. Step Definitions (`src/test/java/com/booker/stepdef`)

- **`AuthSteps`**
    - Sets up credentials (valid or invalid).
    - Calls the `/auth` endpoint.
    - Validates:
        - HTTP status codes.
        - Presence and validity of the token.
        - JSON schema for auth success / error responses.

- **`BookingSteps`**
    - Obtains a valid auth token.
    - Builds `BookingDetails` data.
    - Calls the `/booking` endpoint.
    - Validates:
        - HTTP status codes.
        - Booking data in the response.
        - Booking ID is > 0.
        - Booking response JSON schema.

---

### 3. Test Runner (`src/test/java/com/booker/testrunner/TestCaseRunner.java`)

- Configures Cucumber + TestNG execution:
    - `features` path
    - `glue` packages (`com.booker.stepdef`)
    - Plugins (e.g., pretty output, HTML and JSON reports)
- Used by TestNG (`testng.xml`) as the main test class.

---

### 4. JSON Schemas (`src/test/resources/schemas`)

- **`auth-success-schema.json`** – validates successful auth responses (e.g., token field).
- **`auth-error-schema.json`** – validates error auth responses (e.g., `reason` field).
- **`booking-response-schema.json`** – validates booking creation responses (e.g., `bookingid`, `booking` object).

These are used via `SchemaValidator` utility and Rest Assured’s `JsonSchemaValidator`.

---

### 5. Configuration & Logging

- **`config.properties`**  
  Holds configurable properties such as:
    - Base URL
    - Auth credentials (`auth.username`, `auth.password`)
    - Other test-related settings

- **`extent.properties`** & **`extent-reporter-config.xml`**  
  Configure Extent Reports (theme, title, output paths).

- **`log4j2.xml`**  
  Configures application logging (log levels, appenders, log file locations).

---

## Prerequisites

Before running the tests, ensure the following:

1. **Java**
    - Install **Java 11+** (or the version required by the project). The project has been tested on Java 25
    - Verify:
      ```bash
      java -version
      ```

2. **Maven**
    - Install **Apache Maven 3.x**.
    - Verify:
      ```bash
      mvn -version
      ```

3. **IDE (optional but recommended)**
    - IntelliJ IDEA (Community or Ultimate) with:
        - **Maven** support
        - **Cucumber for Java** plugin
        - **Gherkin** plugin

4. **Network Access**
    - Ensure your machine can reach `https://restful-booker.herokuapp.com/`
      (project relies on this public API).

5. **Configuration**
    - Confirm `config.properties` has valid entries:
        - Base URL (e.g., `base.url=https://restful-booker.herokuapp.com`)
        - Valid credentials:
            - `auth.username`
            - `auth.password`
    - Adjust any paths or environment-specific values if needed.

6. **Dependencies**
    - In the project root, download all Maven dependencies:
      ```bash
      mvn clean compile -U
      ```

---

## How to Run Tests

You can run tests via **Maven**, **TestNG**, or **from your IDE**.

### 1. Run All Tests with Maven

From the project root:

Or, in IntelliJ:

1. Right-click `testng.xml`.
2. Select **Run 'testng.xml'**.

---

### 3. Run Tests by Tag (Cucumber / TestNG)

If the runner is configured to use tags (commonly via a Cucumber option like `tags = "@all"`), you can override or filter via Maven properties or by editing the runner.

Example (if your runner reads a tag system property):


Common tags used in this project:

- `@auth or @createBooking or 
        @updateBooking` – all scenarios.
- `@booking` – booking-related scenarios.
- `@positive` – positive test cases.
- `@negative` – negative test cases.

---

### 4. Running Individual Scenarios from IDE

In IntelliJ IDEA:

1. Open a `.feature` file (`auth.feature` or `create-booking.feature`).
2. Click the gutter icon (green run triangle) next to:
    - A **scenario** – runs only that scenario.
    - The **feature** line – runs all scenarios in that file.
3. Choose **Run** to execute with the configured Cucumber + TestNG runner.

---

## Reports

After a test run, you can inspect:

- **TestNG Reports** (HTML, XML):  
  `target/surefire-reports/` and `test-output/`
- **Extent Reports**:  
  `test-output/ExtentReport.html`  
  `test-output/SparkReport/` (if configured)
- **Cucumber Reports** (if enabled):  
  `test-output/cucumber-reports/`

Open the HTML files in a browser to review detailed execution and step-level logs.

---

## Extending the Suite

To add new tests:

1. **Add a new feature file** in `src/test/resources/features/`.
2. **Define step definitions** in `src/test/java/com/booker/stepdef/`.
3. **Update or add schemas** for new endpoints in `src/test/resources/schemas/`.
4. Ensure the runner (`TestCaseRunner`) points to the correct `features` and `glue` packages.
5. Run tests using the instructions above.

---


---