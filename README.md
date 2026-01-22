# Automation of Registration Page

This project contains automated tests for the registration page using Selenium and TestNG.

## Requirements

- Java 17
- Maven
- Chrome browser

## How to Run

1. Clone or download the project

2. Install dependencies:
```bash
mvn clean install
```

3. Run tests:
```bash
mvn clean test
```

## Test Scenarios Covered

- Valid user registration flow
- Duplicate email registration check
- Invalid email format validation
- Weak password validation
- Terms & conditions checkbox verification
- Phone number validation 
- Empty field validations

## Notes

- Screenshots are captured automatically on test failures (saved in `screenshots/` folder)
- The framework uses Page Object Model pattern
- Test data is managed through TestNG DataProviders
- Explicit waits are used for handling dynamic elements

## Test Reports

After running tests, check the reports at:
`target/surefire-reports/index.html`

