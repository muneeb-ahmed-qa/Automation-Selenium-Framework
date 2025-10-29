# Selenium Test Automation Framework

A comprehensive, enterprise-grade Selenium automation framework built with Java, TestNG, and Maven for web application testing. This framework demonstrates advanced automation practices and is designed for showcasing professional testing capabilities.

## 🚀 Features

- **Page Object Model (POM)** - Clean, maintainable test architecture
- **Data-Driven Testing** - Excel-based test data management
- **Cross-Browser Support** - Chrome, Firefox, and Headless execution
- **Advanced Reporting** - ExtentReports with screenshots and detailed logs
- **Dynamic Wait Mechanisms** - FluentWait with custom timeouts and polling
- **BDD Support** - Cucumber with Gherkin for business-readable tests
- **Email Integration** - Gmail API for email verification workflows
- **API Testing** - REST Assured integration for API validation
- **Encryption Support** - Secure credential management
- **Parallel Execution** - TestNG parallel test execution
- **CI/CD Ready** - GitHub Actions workflow included

## 🏗️ Architecture

```
src/main/java/testproject/
├── pages/           # Page Object Model classes
├── tests/           # Test classes and base test setup
├── utility/         # Utility classes and helpers
└── config/          # Configuration files

src/bdd-tests/       # BDD Test Structure
├── java/testproject/bdd/
│   ├── BDDTestRunner.java   # Main BDD test runner
│   ├── BDDSmokeTestRunner.java # Smoke test runner
│   └── stepdefinitions/
│       └── RegistrationStepDefinitions.java # Gherkin step implementations
└── resources/features/
    └── registration_flow.feature # Gherkin feature files
```

## 🛠️ Technologies Used

- **Java 8+**
- **Selenium WebDriver 4.18.1**
- **TestNG 7.9.0**
- **Maven 3.8.1**
- **ExtentReports 3.1.5**
- **Apache POI** (Excel handling)
- **Log4j2** (Logging)
- **REST Assured** (API testing)
- **WebDriverManager** (Driver management)

## 📋 Prerequisites

- Java 8 or higher
- Maven 3.6+
- Chrome/Firefox browser
- Gmail account (for email verification tests)

## ⚙️ Setup Instructions

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd Automation-Selenium
   ```

2. **Install dependencies**
   ```bash
   mvn clean install
   ```

3. **Configure test data**
   - Update `TestData/TestSuite_Setup.xlsx` with your environment details
   - Update `TestData/RegistrationFlowTestData.xlsx` with test data

4. **Set up Gmail credentials**
   - Update Gmail credentials in the test suite setup file
   - Ensure Gmail account has "Less secure app access" enabled

5. **Run tests**
   ```bash
   mvn test
   ```

## 🧪 Test Execution

### Run all tests
```bash
mvn test
```

### Run specific test suite
```bash
mvn test -DsuiteXmlFile=testng-dailysuite.xml
```

### Run registration flow tests
```bash
mvn test -DsuiteXmlFile=RegistrationFlowTestSuite.xml
```

### Run BDD tests
```bash
# Run all BDD tests
mvn test -Dtest=BDDTestRunner

# Run smoke tests only
mvn test -Dtest=BDDSmokeTestRunner

# Run by tags
mvn test -Dcucumber.filter.tags="@smoke"
```

### Run with specific browser
```bash
mvn test -Dbrowser=chrome
```

## 📊 Reports

- **ExtentReports**: Located in `reports/` directory
- **Test Logs**: Located in `logs/` directory
- **Screenshots**: Captured on test failures

## 🔧 Configuration

### Environment Configuration
Update `TestData/TestSuite_Setup.xlsx` with:
- Environment URLs
- API endpoints
- Database connections
- Email configurations

### Browser Configuration
Supported browsers:
- Chrome (default)
- Firefox
- Headless Chrome

## 📁 Project Structure

```
Automation-Selenium/
├── src/main/java/testproject/
│   ├── pages/              # Page Object classes
│   │   ├── BasePage.java   # Base page with common methods
│   │   ├── RegistrationPage.java # Registration page (generic)
│   │   └── SignUpPage.java # Sign-up page (original)
│   ├── tests/              # Test classes
│   │   ├── BaseDriverTest.java    # Base test setup
│   │   ├── TestRegistrationFlow.java # Registration flow tests (generic)
│   │   └── TestSignUpFlow.java    # Sign-up flow tests (original)
│   └── utility/            # Utility classes
│       ├── Constants.java         # Test constants
│       ├── ExcelUtil.java         # Excel data handling
│       ├── EmailAccountHandler.java # Email operations (generic)
│       ├── ExtentManager.java     # Report management
│       └── CommonUtil.java        # Common utilities
├── src/bdd-tests/          # BDD Test Structure
│   ├── java/testproject/bdd/
│   │   ├── BDDTestRunner.java     # Main BDD test runner
│   │   ├── BDDSmokeTestRunner.java # Smoke test runner
│   │   └── stepdefinitions/
│   │       └── RegistrationStepDefinitions.java # Gherkin step implementations
│   └── resources/features/
│       └── registration_flow.feature # Gherkin feature files
├── TestData/               # Test data files
├── config/                 # Configuration files
├── docs/                   # Documentation
│   ├── BDD_GUIDE.md        # BDD implementation guide
│   ├── ARCHITECTURE.md     # Framework architecture
│   ├── DYNAMIC_WAITS.md    # Dynamic waits documentation
│   ├── SETUP_GUIDE.md      # Setup instructions
│   └── CI_CD_GUIDE.md      # CI/CD workflow guide
├── reports/                # Test reports
├── logs/                   # Test logs
└── pom.xml                 # Maven configuration
```

## 🎯 Key Features Demonstrated

### 1. Page Object Model
- Clean separation of test logic and page interactions
- Reusable page components
- Maintainable locator management

### 2. Data-Driven Testing
- Excel-based test data management
- Dynamic test execution based on data
- Environment-specific configurations

### 3. Advanced Reporting
- Detailed test execution reports
- Screenshot capture on failures
- Email integration for report distribution

### 4. Email Verification
- Gmail API integration
- Automated email verification workflows
- Dynamic email content validation

### **5. Dynamic Wait Mechanisms**
- FluentWait with custom timeouts and polling intervals
- Multiple wait conditions (visibility, clickability, text, attributes)
- Exception handling for robust test execution
- Performance optimization with intelligent waiting

### **6. BDD (Behavior-Driven Development)**
- **Cucumber with Gherkin syntax** - Natural language test scenarios
- **Business-readable tests** - Stakeholder-friendly documentation
- **Comprehensive step definitions** - 40+ reusable step implementations
- **Multiple test runners** - BDDTestRunner, BDDSmokeTestRunner
- **Tag-based execution** - @smoke, @positive, @negative, @integration
- **Data-driven BDD** - Excel integration with Gherkin scenarios
- **Parallel BDD execution** - Multi-threaded scenario execution
- **Enhanced reporting** - Cucumber + ExtentReports integration

### **7. API Testing Integration**
- REST Assured for API validation
- Network response monitoring
- End-to-end testing capabilities

## 🚀 CI/CD Integration

The project includes GitHub Actions workflow for:
- **Selective test execution** - Runs only on important changes
- **Cross-browser testing** - Chrome and Firefox support
- **Multiple test types** - Traditional, BDD, and Smoke tests
- **Manual triggers** - Run specific test suites on demand
- **Report generation** - Automated test reports and artifacts
- **Security scanning** - OWASP dependency checks
- **Code quality** - SpotBugs, Checkstyle, and coverage reports

### CI/CD Triggers:
- **Push to main** - Ignores documentation-only changes
- **Pull requests** - Full test suite validation
- **Scheduled runs** - Daily at 2 AM UTC
- **Manual execution** - Choose test type (all, smoke, bdd, traditional)

## 📈 Best Practices Implemented

- **SOLID Principles** - Clean, maintainable code
- **DRY Principle** - Reusable components
- **Exception Handling** - Robust error management
- **Logging** - Comprehensive test logging
- **Configuration Management** - Environment-specific settings
- **Security** - Encrypted credential management

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 👨‍💻 Author

**Muneeb Ahmed - https://www.linkedin.com/in/muneeb-ahmed-0123**
- GitHub: [@yourusername](https://github.com/yourusername)
- LinkedIn: [Your LinkedIn Profile](https://linkedin.com/in/yourprofile)

## 📞 Contact

For questions or collaboration opportunities, please reach out via:
- Email: your.email@example.com
- LinkedIn: [Your LinkedIn Profile](https://linkedin.com/in/yourprofile)

---

⭐ **Star this repository if you find it helpful!**
