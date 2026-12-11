# TaskFlow – Software Testing and Quality Assurance

## Project Overview

This project focuses on testing the TaskFlow task management web application using different software testing tools and automation frameworks.

The objective is to perform automated functional testing, end-to-end testing, continuous integration, and performance testing to evaluate the application's functionality and reliability.

**Application Under Test:** https://taskflow-68482.web.app/

## Tools and Technologies

| Tool | Purpose |
|---|---|
| Java | Programming language for Selenium automation |
| Selenium WebDriver | Browser automation |
| TestNG | Test execution and test management |
| Maven | Build and dependency management |
| Cypress | End-to-end testing |
| Jenkins | Continuous Integration |
| Apache JMeter | Performance testing |
| Git and GitHub | Version control and project hosting |

## Project Structure

```text
TaskManage-STQA/
├── README.md
└── TaskFlow_STQA/
    ├── Jenkinsfile
    ├── pom.xml
    ├── src/
    │   └── test/
    │       ├── java/
    │       └── resources/
    ├── cypress-tests/
    │   ├── cypress/
    │   └── package.json
    ├── JMeter/
    │   ├── Scenario1_Baseline.jmx
    │   ├── LoadTest/
    │   └── StressTest/
    └── screenshots/
        ├── Selenium/
        ├── Cypress/
        └── Jenkins/
```

## Testing Performed

### 1. Selenium Automation Testing

- Implemented using Java, Selenium WebDriver, TestNG, and Maven.
- Followed the Page Object Model (POM) design pattern.
- Automated test scenarios:
  - Create a new task.
  - Search for a task.
  - Update task details.
  - Assign a task.
  - Update task status.

**Result:** 5 test cases passed successfully with 0 failures.

Run the tests:

```bash
cd TaskFlow_STQA
mvn clean test
```

### 2. Cypress End-to-End Testing

- Implemented using Cypress and JavaScript.
- Tested the task creation workflow.
- Verified that the newly created task appears in the application.

Run Cypress:

```bash
cd TaskFlow_STQA/cypress-tests
npx cypress open
```

### 3. Jenkins Continuous Integration

- Configured a Jenkins Pipeline integrated with the GitHub repository.
- Used a `Jenkinsfile` to define the pipeline stages.
- Pipeline stages include:
  - Checkout source code.
  - Setup environment.
  - Setup test credentials.
  - Execute Selenium tests using Maven.

**Result:** Pipeline execution completed successfully.

### 4. Apache JMeter Performance Testing

Three performance testing scenarios were prepared for the TaskFlow application.

**Baseline Test**
- 5 virtual users.
- 5-second ramp-up.
- 2 iterations.
- 10 planned requests.

**Load Test**
- 50 virtual users.
- 25-second ramp-up.
- 2 iterations.
- 100 planned requests.

**Stepped Stress Test**
- Stage 1: 25 virtual users.
- Stage 2: 50 virtual users.
- Stage 3: 75 virtual users.
- 15-second ramp-up and 2 iterations per stage.
- 300 planned requests in total.

The test plans use HTTP GET requests to access the application's homepage. Actual execution results should be interpreted from the generated JMeter reports.

Run the baseline test:

```bash
cd TaskFlow_STQA
jmeter -n -t JMeter/Scenario1_Baseline.jmx \
-l JMeter/results/baseline-results.jtl \
-e -o JMeter/report
```

## Key Outcomes

- Automated functional testing using Selenium.
- End-to-end workflow testing using Cypress.
- Automated test execution through a Jenkins Pipeline.
- Performance testing using Apache JMeter.
- Version control and project management using GitHub.

## Limitations

- JMeter tests focus on HTTP requests to the application's homepage rather than complete user workflows.
- The stepped stress test evaluates only the configured user levels and does not establish the application's maximum capacity.
- Testing results may vary depending on network conditions and server response.

## Author

Shweta Shetty

