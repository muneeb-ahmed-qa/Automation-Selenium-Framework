# Setup Guide

This guide will help you set up the Selenium Test Automation Framework on your local machine.

## 📋 Prerequisites

### Required Software
- **Java 8 or higher** (JDK recommended)
- **Maven 3.6+**
- **Git** (for version control)
- **Chrome Browser** (latest version)
- **Firefox Browser** (latest version, optional)

### Required Accounts
- **Gmail Account** (for email verification tests)
- **GitHub Account** (for repository access)

## 🚀 Installation Steps

### 1. Clone the Repository
```bash
git clone https://github.com/yourusername/selenium-test-framework.git
cd selenium-test-framework
```

### 2. Verify Java Installation
```bash
java -version
javac -version
```
Ensure you have Java 8 or higher installed.

### 3. Verify Maven Installation
```bash
mvn -version
```
Ensure you have Maven 3.6 or higher installed.

### 4. Install Dependencies
```bash
mvn clean install
```

### 5. Verify BDD Dependencies
The framework includes Cucumber BDD dependencies. Verify they are installed:
```bash
mvn dependency:tree | grep cucumber
```
You should see:
- cucumber-java
- cucumber-testng
- cucumber-picocontainer
- cucumber-reporting

## ⚙️ Configuration

### 1. Environment Setup

#### Create Environment Configuration
1. Copy the sample configuration file:
   ```bash
   cp config/sample_ObjectRepository.properties config/ObjectRepository.properties
   ```

2. Update `config/ObjectRepository.properties` with your application's locators.

#### Configure Test Data
1. Copy the sample test data files:
   ```bash
   cp TestData/sample_TestSuite_Setup.xlsx TestData/TestSuite_Setup.xlsx
   cp TestData/sample_RegistrationFlowTestData.xlsx TestData/RegistrationFlowTestData.xlsx
   ```

2. Update the Excel files with your test data:
   - **TestSuite_Setup.xlsx**: Environment details, browser configurations
   - **RegistrationFlowTestData.xlsx**: Test case data, user information

### 2. Gmail Configuration

#### Enable Gmail API Access
1. Go to [Google Cloud Console](https://console.cloud.google.com/)
2. Create a new project or select existing one
3. Enable Gmail API
4. Create credentials (OAuth 2.0 or App Password)

#### Configure Gmail Credentials
1. Update `TestData/TestSuite_Setup.xlsx` with your Gmail credentials
2. Ensure Gmail account has "Less secure app access" enabled (if using App Password)

### 3. Browser Configuration

#### Chrome Setup
1. Chrome browser will be automatically managed by WebDriverManager
2. For custom Chrome installation, update the path in `Constants.java`

#### Firefox Setup
1. Firefox browser will be automatically managed by WebDriverManager
2. For custom Firefox installation, update the path in `Constants.java`

## 🧪 Running Tests

### 1. Run All Tests
```bash
mvn test
```

### 2. Run Specific Test Suite
```bash
mvn test -DsuiteXmlFile=testng-dailysuite.xml
```

### 3. Run with Specific Browser
```bash
mvn test -Dbrowser=chrome
mvn test -Dbrowser=firefox
mvn test -Dbrowser=headless
```

### 4. Run with Environment Variables
```bash
mvn test -Dapp.password=your_password -Demail.password=your_email_password -Dencryption.key=your_key -Dtest.org.name=your_org
```

## 📊 Viewing Results

### 1. Test Reports
- **Location**: `reports/` directory
- **Format**: HTML reports with screenshots
- **Open**: Open `reports/Test-Automaton-Report.html` in your browser

### 2. Test Logs
- **Location**: `logs/` directory
- **Format**: Log files with detailed execution information
- **View**: Use any text editor to view log files

### 3. Screenshots
- **Location**: `Screenshots/` directory
- **Captured**: On test failures
- **Format**: PNG images

## 🔧 Troubleshooting

### Common Issues

#### 1. Java Version Issues
```bash
# Check Java version
java -version

# Set JAVA_HOME if needed
export JAVA_HOME=/path/to/java
```

#### 2. Maven Issues
```bash
# Clean Maven cache
mvn clean

# Reinstall dependencies
mvn clean install
```

#### 3. Browser Driver Issues
```bash
# Update WebDriverManager
mvn clean compile

# Check browser installation
google-chrome --version
firefox --version
```

#### 4. Gmail Authentication Issues
- Verify Gmail credentials in test data
- Check Gmail account security settings
- Ensure API access is enabled

#### 5. Test Data Issues
- Verify Excel files are not corrupted
- Check file paths in configuration
- Ensure test data format matches expected structure

### Debug Mode

#### Enable Debug Logging
1. Update `log4j2.xml`:
   ```xml
   <Logger name="testproject.utility" level="debug" additivity="false">
   ```

#### Run Tests in Debug Mode
```bash
mvn test -Ddebug=true
```

## 🚀 Advanced Configuration

### 1. Parallel Execution
Update `testng-dailysuite.xml`:
```xml
<suite name="TestSuite" parallel="methods" thread-count="3">
```

### 2. Custom Test Data
Create custom test data files:
1. Add new Excel files to `TestData/` directory
2. Update test classes to use new data files
3. Configure data providers in test classes

### 3. Custom Reporting
Extend reporting capabilities:
1. Modify `ExtentManager.java` for custom report configuration
2. Add custom listeners in `ExtentReportListener.java`
3. Update report templates as needed

### 4. Environment-Specific Configuration
Create environment-specific configurations:
1. Create environment-specific property files
2. Update `Constants.java` to load environment-specific settings
3. Use Maven profiles for different environments

## 🎭 BDD Test Execution

### Running BDD Tests

#### 1. Run All BDD Tests
```bash
mvn test -Dtest=BDDTestRunner
```

#### 2. Run Smoke Tests Only
```bash
mvn test -Dtest=BDDSmokeTestRunner
```

#### 3. Run by Tags
```bash
# Run only positive scenarios
mvn test -Dcucumber.filter.tags="@positive"

# Run only smoke tests
mvn test -Dcucumber.filter.tags="@smoke"

# Run negative scenarios
mvn test -Dcucumber.filter.tags="@negative"

# Run integration tests
mvn test -Dcucumber.filter.tags="@integration"
```

#### 4. Run Specific Feature
```bash
mvn test -Dcucumber.options="--features src/bdd-tests/resources/features/registration_flow.feature"
```

#### 5. Generate BDD Reports
```bash
mvn test -Dtest=BDDTestRunner
# Reports will be generated in target/cucumber-reports/
```

### BDD Configuration

#### 1. Feature File Location
- **Path**: `src/bdd-tests/resources/features/`
- **Format**: `.feature` files with Gherkin syntax
- **Organization**: Grouped by functionality

#### 2. Step Definitions
- **Path**: `src/bdd-tests/java/testproject/bdd/stepdefinitions/`
- **Naming**: `*StepDefinitions.java`
- **Organization**: One class per feature or functionality

#### 3. Test Runners
- **BDDTestRunner**: Complete BDD execution
- **BDDSmokeTestRunner**: Critical functionality only
- **Configuration**: Located in `src/bdd-tests/java/testproject/bdd/`

### BDD Best Practices

#### 1. Feature File Design
- Use descriptive scenario names
- Keep scenarios focused and atomic
- Use proper Given-When-Then structure
- Include appropriate tags

#### 2. Step Definition Implementation
- Keep steps reusable and generic
- Avoid hardcoded values
- Use proper error handling
- Implement data table processing

#### 3. Test Data Management
- Use external data sources when possible
- Implement proper test data cleanup
- Avoid data dependencies between tests
- Use data tables for structured input

## 📚 Additional Resources

### Documentation
- [Selenium WebDriver Documentation](https://selenium-python.readthedocs.io/)
- [TestNG Documentation](https://testng.org/doc/)
- [Maven Documentation](https://maven.apache.org/guides/)
- [ExtentReports Documentation](https://extentreports.com/)

### Best Practices
- Keep test data separate from test code
- Use meaningful test names and descriptions
- Implement proper error handling
- Maintain clean and readable code
- Regular code reviews and refactoring

### Support
- Check GitHub Issues for known problems
- Create new issues for bugs or feature requests
- Review documentation for common solutions
- Contact maintainers for urgent issues

## 🔄 Updates and Maintenance

### Regular Updates
1. **Dependencies**: Update Maven dependencies regularly
2. **Browsers**: Keep browsers updated to latest versions
3. **Java**: Update Java version as needed
4. **Framework**: Update framework components

### Backup and Recovery
1. **Code**: Regular Git commits and pushes
2. **Data**: Backup test data files
3. **Configuration**: Version control configuration files
4. **Reports**: Archive important test reports

### Performance Monitoring
1. **Execution Time**: Monitor test execution duration
2. **Resource Usage**: Track memory and CPU usage
3. **Failure Rate**: Monitor test failure rates
4. **Coverage**: Track test coverage metrics
