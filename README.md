# The-Internet Playwright Java Suite

Playwright Java + TestNG automation project covering JavaScript alerts/prompts, multi-window popups, dynamic loading waits, and HTML web table extraction on `the-internet.herokuapp.com`.

## Tech Stack
- Java 17
- Playwright for Java (1.49.0)
- TestNG (7.10.2)
- Maven

## Project Structure
- [pom.xml](pom.xml) - Maven dependencies and Surefire suite setup
- [testng.xml](testng.xml) - TestNG suite configuration
- [BaseTest.java](src/test/java/tests/BaseTest.java) - Browser and isolated BrowserContext lifecycle
- [AlertsAndWindowsTest.java](src/test/java/tests/AlertsAndWindowsTest.java) - JS Confirm/Prompt dialog handling and popup window assertions
- [DynamicAndTablesTest.java](src/test/java/tests/DynamicAndTablesTest.java) - Auto-waiting dynamic loading checks and web table column assertions

## Running Tests
```bash
mvn clean test
```
