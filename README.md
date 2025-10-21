# SauceDemo BDD Automation Framework

This project automates the pre-interview exercise for QA Engineer candidates.

### Tech Stack
- Java + Maven
- Selenium WebDriver
- Cucumber (BDD)
- JUnit
- POM + PageFactory

### Scenario
1. Open SauceDemo site
2. Login with `standard_user` / `secret_sauce`
3. Identify the highest-priced product (without sorting)
4. Add it to the cart
5. Verify it appears in the cart

### Run Tests
```bash
mvn test
```

Reports are generated under:
```
target/cucumber-report.html
```
