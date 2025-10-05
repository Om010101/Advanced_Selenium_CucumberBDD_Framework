# Advanced Selenium Cucumber BDD Framework

Hi there! 👋 I've created this test automation framework from scratch using Selenium WebDriver, Cucumber BDD, and Java. It follows the Page Object Model design pattern and incorporates various best practices I've learned throughout my automation journey.

## 🛠 Framework Architecture

```
src
├── main/java
│   └── com/om/framework
│       ├── base
│       │   ├── BaseClass.java
│       │   └── DriverFactory.java
│       └── utils
│           ├── ConfigReader.java
│           └── Log.java
└── test/java
    └── com/om/framework
        ├── hooks
        │   └── Hooks.java
        ├── pages
        │   ├── LoginPage.java
        │   └── BookMyShowPage.java
        ├── stepdefs
        │   ├── LoginStepDefs.java
        │   └── BookMyShowStepDefs.java
        └── runner
            └── TestRunner.java
```

## 🚀 Features

- **Page Object Model**: Maintainable and reusable code structure
- **Cucumber BDD**: Writing test cases in plain English (Gherkin syntax)
- **Data Driven**: Support for handling test data through external files
- **Cross Browser Testing**: Support for Chrome, Firefox, and Edge
- **Logging**: Detailed logging with Log4j2
- **Screenshots**: Automatic capture on test failure
- **Parallel Execution**: TestNG support for parallel test execution
- **HTML Reports**: Comprehensive test execution reports
- **Self-Healing Locators**: Smart element location that adapts to UI changes

## 📚 Libraries & Tools Used

- Java JDK 11
- Selenium WebDriver 4.25.0
- Cucumber 7.20.1
- TestNG 7.10.2
- Log4j2
- WebDriverManager
- Maven

## ⚙️ Prerequisites

1. Java JDK 11 or higher
2. Maven 3.9.0 or higher
3. Chrome/Firefox/Edge browser
4. Any IDE (IntelliJ IDEA recommended)

## 🏃‍♂️ Running Tests

### Running All Tests
```bash
mvn clean test
```

### Running Specific Test Tags
```bash
mvn clean test -Dcucumber.filter.tags="@BookMyShow"
```

### Running Tests with Different Browser
```bash
mvn clean test -Dbrowser=firefox
```

## 🎯 Test Examples

### BookMyShow Ticket Booking
```gherkin
@UI @BookMyShow
Scenario: Book movie tickets on BookMyShow
  Given user is on BookMyShow homepage
  When user selects "Mumbai" as city
  And user searches for movie "Latest Movie"
  And user selects the first available show
  And user selects "2" seats
  And user proceeds to payment
  Then booking summary should be displayed correctly
```

## 📋 Configuration

The framework uses a `Config.properties` file for managing test configurations:

```properties
baseUrl=https://in.bookmyshow.com
browser=chrome
headless=false
implicitWait=10
defaultCity=Mumbai
```

## 📊 Reporting

After test execution, you can find:
- HTML reports in: `target/cucumber-reports.html`
- Logs in: `test-output/logs/automation.log`
- Screenshots of failures in: `test-output/screenshots`

## 🤝 Contributing

Feel free to fork this repository, create a branch, and submit a pull request. I'm always open to improvements and suggestions!

## ✨ Future Enhancements

- [ ] Add API testing capabilities
- [ ] Implement parallel execution
- [ ] Add more robust reporting with Extent Reports
- [ ] Docker integration for containerized execution
- [ ] CI/CD pipeline integration

For detailed information about planned AI improvements and future enhancements, please refer to [Improvements_InPipeline.md](Improvements_InPipeline.md)
- Enhanced test result analysis and reporting
- Tools to consider: GPT models, BERT


## 📬 Contact

If you have any questions or suggestions, feel free to connect with me on [LinkedIn](www.linkedin.com/in/om-sankpal) or raise an issue in this repository.

---
Happy Testing! 🎉
