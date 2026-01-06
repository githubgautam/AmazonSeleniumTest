# Amazon Selenium Test Suite

A comprehensive Selenium WebDriver test automation framework for Amazon.com, demonstrating best practices and the power of automated testing.

## 🎯 Overview

This test suite showcases the strengths of Selenium-based automated testing through:
- **Page Object Model (POM)** design pattern for maintainability
- **TestNG** framework for test organization and execution
- **Multiple test scenarios** covering search, navigation, and product interactions
- **Cross-browser support** (Chrome, Firefox, Edge)
- **Detailed logging** and reporting capabilities
- **Reusable utility methods** for common operations

## 📋 Prerequisites

Before running the tests, ensure you have:
- **Java JDK 11** or higher installed
- **Maven 3.6+** installed
- **Internet connection** (to download dependencies and access Amazon.com)
- A supported web browser (Chrome recommended)

## 🚀 Getting Started

### 1. Clone or Download the Project

```bash
cd f:\AmazonSeleniumTest
```

### 2. Install Dependencies

Maven will automatically download all required dependencies:

```bash
mvn clean install -DskipTests
```

### 3. Run Tests

#### Run All Tests:
```bash
mvn test
```

#### Run Specific Test Suite:
```bash
mvn test -Dtest=HomePageTest
mvn test -Dtest=SearchFunctionalityTest
mvn test -Dtest=ProductDetailsTest
mvn test -Dtest=IntegrationTest
```

#### Run with TestNG XML:
```bash
mvn clean test -DsuiteXmlFile=testng.xml
```

#### Run with Specific Browser:
```bash
mvn test -Dbrowser=chrome
mvn test -Dbrowser=firefox
mvn test -Dbrowser=edge
```

## 📁 Project Structure

```
AmazonSeleniumTest/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/amazon/automation/
│   │           ├── pages/              # Page Object Model classes
│   │           │   ├── BasePage.java
│   │           │   ├── HomePage.java
│   │           │   ├── SearchResultsPage.java
│   │           │   └── ProductDetailsPage.java
│   │           └── utils/              # Utility classes
│   │               └── TestUtils.java
│   └── test/
│       ├── java/
│       │   └── com/amazon/automation/
│       │       ├── base/               # Base test configuration
│       │       │   └── BaseTest.java
│       │       └── tests/              # Test classes
│       │           ├── HomePageTest.java
│       │           ├── SearchFunctionalityTest.java
│       │           ├── ProductDetailsTest.java
│       │           └── IntegrationTest.java
│       └── resources/
│           └── log4j2.xml              # Logging configuration
├── pom.xml                             # Maven dependencies
├── testng.xml                          # TestNG suite configuration
└── README.md                           # This file
```

## 🧪 Test Scenarios

### Homepage Tests
- ✅ Verify homepage loads successfully
- ✅ Validate search box functionality
- ✅ Check navigation links presence
- ✅ Verify cart icon display
- ✅ Test Best Sellers navigation

### Search Functionality Tests
- ✅ Basic search operations
- ✅ Search with category selection
- ✅ Product titles display validation
- ✅ Results count verification
- ✅ Sponsored results detection
- ✅ Multiple consecutive searches

### Product Details Tests
- ✅ Product page loading
- ✅ Price display validation
- ✅ Rating and reviews verification
- ✅ Add to Cart button presence
- ✅ Product images display
- ✅ Availability status check
- ✅ Breadcrumbs navigation

### Integration Tests
- ✅ End-to-end search and view workflow
- ✅ Multi-page navigation
- ✅ Search variations with different keywords

## 🎨 Key Features

### 1. Page Object Model (POM)
Clean separation of page elements and test logic for better maintainability:
```java
HomePage homePage = new HomePage(driver);
SearchResultsPage resultsPage = homePage.searchFor("laptop");
```

### 2. Automatic Driver Management
No need to manually download browser drivers - WebDriverManager handles it:
```java
WebDriverManager.chromedriver().setup();
```

### 3. Detailed Logging
Comprehensive logging using Log4j2 for debugging and tracking:
```java
logger.info("Starting test: Verify homepage loads");
```

### 4. Flexible Configuration
Easily switch browsers and customize settings via parameters:
```xml
<parameter name="browser" value="chrome"/>
```

### 5. Reusable Utilities
Common operations centralized in utility classes:
```java
TestUtils.waitForElementToBeVisible(driver, locator, 10);
TestUtils.scrollToElement(driver, element);
```

## 📊 Strengths of Automated Testing Demonstrated

### ⚡ Speed & Efficiency
- Run 20+ test cases in minutes vs hours of manual testing
- Parallel execution capability for even faster results
- Instant feedback on functionality

### 🔄 Repeatability
- Same tests execute consistently every time
- No human error or oversight
- Reliable regression testing

### 📈 Scalability
- Easily add new test cases
- Scale across multiple browsers and environments
- Handle large test suites efficiently

### 🎯 Accuracy
- Precise element location and interaction
- Detailed assertions and validations
- Comprehensive coverage of edge cases

### 💰 Cost-Effective
- Reduce manual testing time and costs
- Early bug detection saves money
- Automated regression testing for every release

### 📝 Documentation
- Tests serve as living documentation
- Clear understanding of system behavior
- Easy onboarding for new team members

## 🔧 Configuration

### Browser Configuration
Edit the browser parameter in [testng.xml](testng.xml):
```xml
<parameter name="browser" value="chrome"/>
```

Supported browsers: `chrome`, `firefox`, `edge`

### Timeout Configuration
Modify timeouts in [BaseTest.java](src/test/java/com/amazon/automation/base/BaseTest.java):
```java
protected static final int IMPLICIT_WAIT = 10;
protected static final int PAGE_LOAD_TIMEOUT = 30;
```

## 📝 Logging

Logs are generated in the `logs/` directory with the following information:
- Test execution steps
- Element interactions
- Assertion results
- Error messages with stack traces

## 🐛 Troubleshooting

### Tests fail to start
- Verify Java and Maven are properly installed
- Check internet connectivity
- Ensure browser is installed

### Element not found errors
- Amazon's website may have changed - update locators
- Increase wait times if pages load slowly
- Check if you're being redirected to a different Amazon region

### Browser driver issues
- WebDriverManager should auto-download drivers
- Manually update Chrome/Firefox/Edge to the latest version
- Clear Maven cache: `mvn dependency:purge-local-repository`

## 🚧 Future Enhancements

- [ ] Add more test scenarios (login, checkout, wishlist)
- [ ] Implement ExtentReports for HTML test reports
- [ ] Add screenshot capture on test failures
- [ ] Integrate with CI/CD pipeline (Jenkins, GitHub Actions)
- [ ] Add data-driven testing with external data sources
- [ ] Implement parallel test execution
- [ ] Add API testing for backend validation
- [ ] Cross-browser testing on cloud platforms (BrowserStack, Sauce Labs)

## 📄 License

This project is for demonstration and educational purposes only.

## 👤 Author

Created to showcase Selenium WebDriver automation capabilities and best practices.

## 📞 Support

For questions or issues:
1. Check the troubleshooting section above
2. Review TestNG and Selenium documentation
3. Check browser compatibility and versions

---

**Note**: This test suite is designed for demonstration purposes. Amazon.com's terms of service should be reviewed before running automated tests against their production website. Consider using test environments or creating mock services for extensive automated testing.
