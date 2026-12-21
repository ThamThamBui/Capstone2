# Capstone2 — V Learning (demo2) Selenium Automation

Automated UI test suite for `https://demo2.cybersoft.edu.vn` built with Java, Maven, Selenium WebDriver, TestNG, Log4j2, and Allure.

## Project Structure
```text
pom.xml
testng.xml
.github/workflows/test.yml
src/
  main/java/
    config/         ConfigReader (config.properties + env/system property overrides)
    core/           DriverFactory (ThreadLocal), BasePage (WebDriverWait helpers)
    pages/
      student/      Student page objects
      admin/        Admin page objects
    utils/          JsonDataReader, TestDataGenerator
  test/java/
    base/           BaseTest, TestListener (Log4j2 + Allure failure screenshots)
    student/        Student test suites
    admin/          Admin test suites
  test/resources/
    config.properties
    log4j2.xml
    data/           JSON/CSV test data files
```

## Prerequisites
- JDK (16+ / 17 / 21 — confirm team version in `pom.xml`)
- Apache Maven 3.9+
- Google Chrome (or Edge/Firefox)

## Setup & Run Commands
1. Set test credentials as environment variables (never commit accounts to Git):
   ```powershell
   $env:TEST_STUDENT_USER = "your_student_username"
   $env:TEST_STUDENT_PASS = "your_student_password"
   ```
2. Run the test suite:
   ```powershell
   mvn test
   ```
3. Run headless or override browser/URL:
   ```powershell
   mvn test -Dheadless=true -Dbrowser=chrome
   ```
4. Generate and open the Allure report:
   ```powershell
   mvn allure:serve
   ```

## Team Rules
- No `Thread.sleep()` — use `WebDriverWait` helpers in `core.BasePage`.
- Locators live only in page classes; assertions live only in test classes.
- Use `TestDataGenerator` for unique timestamped data on the shared `demo2` server.
- Work on feature branches and merge via Pull Request.

## Note for Teammate (File Reorganization & Role Pick)
Your initial starter files were **moved into the planned package structure** (nothing was lost):
- `src/main/java/pages/BasePage.java` → `src/main/java/core/BasePage.java`
- `src/main/java/pages/ElearningLoginPage.java` → `src/main/java/pages/student/ElearningLoginPage.java`
- `src/test/java/tests/BaseTest.java` → `src/test/java/base/BaseTest.java`
- `src/test/java/tests/ElearningLoginTest.java` → `src/test/java/student/ElearningLoginTest.java`
- `src/test/java/utils/ConfigReader.java` → `src/main/java/config/ConfigReader.java`

### Which track would you like to take (Person A or Person B)?
- **Person A**:
  - **Features**: Register, login, logout, course list, search, course detail, enroll, profile
  - **Framework & Bonus**: Driver factory, `BasePage`, `BaseTest`, config, wait helpers; GitHub Actions CI & setup/run README
- **Person B**:
  - **Features**: Admin login & access rights, user CRUD, course CRUD, enrollment approval *(or split student side if GV/admin access is unavailable)*
  - **Framework & Bonus**: Logger, Allure report, screenshot on fail, JSON/CSV data readers, test data generator; parallel execution & reports/logs/data README

