# CI/CD Guide

This document explains the Continuous Integration and Continuous Deployment (CI/CD) setup for the Selenium Test Automation Framework.

## 🎯 Overview

The project uses GitHub Actions for automated testing, quality assurance, and deployment. The CI/CD pipeline is designed to be efficient and selective, running only when necessary to save resources and time.

## 🔄 Workflow Triggers

### 1. Automatic Triggers

#### Push to Main Branch
- **When**: Code is pushed to the `main` branch
- **What runs**: Full test suite across all browsers and Java versions
- **Exclusions**: Documentation-only changes (README.md, docs/**/*.md)
- **Purpose**: Ensure main branch stability

#### Pull Requests
- **When**: Pull request is created or updated targeting `main`
- **What runs**: Complete validation pipeline
- **Purpose**: Validate changes before merging

#### Scheduled Runs
- **When**: Daily at 2:00 AM UTC
- **What runs**: Full test suite
- **Purpose**: Catch regressions and ensure system health

### 2. Manual Triggers

#### Workflow Dispatch
- **How**: Go to Actions tab → Select "Selenium Test Automation CI/CD" → Click "Run workflow"
- **Options**:
  - **All Tests**: Complete test suite (default)
  - **Smoke Tests**: Critical functionality only
  - **BDD Tests**: Behavior-driven development tests
  - **Traditional Tests**: TestNG-based tests

## 🏗️ Pipeline Jobs

### 1. Test Execution
- **Matrix Strategy**: Tests across Java 8, 11, 17 and Chrome, Firefox
- **Test Types**: Supports all test types (Traditional, BDD, Smoke)
- **Reports**: Generates ExtentReports and Cucumber reports
- **Artifacts**: Uploads test reports and screenshots

### 2. Security Scanning
- **Tool**: OWASP Dependency Check
- **Purpose**: Identify vulnerable dependencies
- **Reports**: HTML security reports
- **Trigger**: Runs after successful test execution

### 3. Code Quality
- **Tools**: SpotBugs, Checkstyle, JaCoCo
- **Purpose**: Code quality analysis and coverage
- **Reports**: Code coverage and quality metrics
- **Integration**: Codecov for coverage tracking

### 4. Documentation Deployment
- **When**: Only on main branch after all checks pass
- **Purpose**: Deploy generated documentation to GitHub Pages
- **Content**: JavaDoc and Maven site reports

## ⚙️ Configuration

### Environment Variables
The following secrets must be configured in GitHub repository settings:

```yaml
APP_PASSWORD: Encrypted application password
EMAIL_PASSWORD: Encrypted email password
ENCRYPTION_KEY: Encryption key for credentials
TEST_ORG_NAME: Test organization name
```

### Matrix Configuration
```yaml
strategy:
  matrix:
    java-version: [8, 11, 17]
    browser: [chrome, firefox]
```

## 📊 Reports and Artifacts

### Test Reports
- **Location**: `reports/` directory
- **Format**: HTML with screenshots
- **Content**: Test execution details, failures, timing

### Screenshots
- **When**: Captured on test failures
- **Location**: `Screenshots/` directory
- **Purpose**: Debugging failed tests

### Security Reports
- **Tool**: OWASP Dependency Check
- **Format**: HTML
- **Content**: Vulnerability analysis

### Coverage Reports
- **Tool**: JaCoCo
- **Format**: XML and HTML
- **Integration**: Codecov

## 🚀 Best Practices

### 1. Efficient Resource Usage
- **Path Filters**: Ignore documentation-only changes
- **Selective Execution**: Manual triggers for specific test types
- **Matrix Optimization**: Run only necessary combinations

### 2. Quality Gates
- **All Tests Must Pass**: No failing tests allowed
- **Security Checks**: No high-severity vulnerabilities
- **Code Quality**: Pass SpotBugs and Checkstyle checks

### 3. Artifact Management
- **Retention**: Artifacts kept for 30 days
- **Organization**: Clear naming conventions
- **Accessibility**: Easy to download and review

## 🔧 Troubleshooting

### Common Issues

#### 1. Test Failures
- **Check**: Test reports in artifacts
- **Review**: Screenshots for visual issues
- **Debug**: Logs in test execution output

#### 2. Security Scan Failures
- **Review**: Security report artifacts
- **Update**: Vulnerable dependencies
- **Suppress**: False positives if necessary

#### 3. Code Quality Issues
- **Fix**: SpotBugs and Checkstyle violations
- **Improve**: Code coverage if below threshold
- **Review**: Quality metrics in reports

### Debug Mode
Enable debug logging by adding to workflow:
```yaml
- name: Enable debug logging
  run: echo "ACTIONS_STEP_DEBUG=true" >> $GITHUB_ENV
```

## 📈 Monitoring and Metrics

### Key Metrics
- **Test Execution Time**: Track performance trends
- **Success Rate**: Monitor test stability
- **Coverage**: Code coverage percentage
- **Security**: Vulnerability count and severity

### Notifications
- **Email**: Configure in GitHub repository settings
- **Slack**: Integration available via webhooks
- **Teams**: Microsoft Teams integration supported

## 🔄 Maintenance

### Regular Updates
1. **Dependencies**: Update Maven dependencies
2. **Actions**: Update GitHub Actions versions
3. **Java**: Update Java versions in matrix
4. **Browsers**: Update browser versions

### Monitoring
1. **Performance**: Track execution times
2. **Reliability**: Monitor success rates
3. **Security**: Review security reports
4. **Quality**: Track code quality metrics

## 📚 Resources

### Documentation
- [GitHub Actions Documentation](https://docs.github.com/en/actions)
- [OWASP Dependency Check](https://owasp.org/www-project-dependency-check/)
- [SpotBugs Documentation](https://spotbugs.github.io/)
- [JaCoCo Documentation](https://www.jacoco.org/jacoco/)

### Support
- Check GitHub Issues for known problems
- Review workflow logs for detailed information
- Contact maintainers for urgent issues

---

**This CI/CD setup demonstrates professional DevOps practices and ensures high-quality, reliable test automation.**
