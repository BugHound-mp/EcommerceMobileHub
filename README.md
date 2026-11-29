give it ahgain without thethese things
📱 EcommerceMobileHub – Android Mobile Automation Framework

📌 Overview
EcommerceMobileHub is a Java-based Android mobile automation testing framework developed using Appium, Selenium, TestNG, and Maven.

The framework automates mobile application testing for the General Store Android application. It follows the Page Object Model (POM) design pattern to improve code reusability, maintainability, scalability, and readability.

The framework also supports parallel test execution across multiple Android emulators and integrates ExtentReports for test reporting.

🚀 Features
Android mobile application automation using Appium
Page Object Model (POM) design pattern
Java 21
Maven dependency management
TestNG test execution
Parallel execution on multiple Android emulators
ExtentReports integration
Reusable page-level methods
UiAutomator2 automation engine
TestNG XML suite configuration
Modular and maintainable framework architecture
🛠️ Tech Stack
Technology	Purpose
Java 21	Programming language
Appium 10.0.0	Mobile automation
Selenium 4.35.0	WebDriver support
TestNG 7.11.0	Test execution
Maven	Build and dependency management
ExtentReports 5.1.2	Test reporting
UiAutomator2	Android automation driver
Eclipse IDE	Development environment
Android Emulator	Mobile testing
🏗️ Framework Architecture
The framework follows the Page Object Model (POM) architecture.

Project Structure
EcommerceMobileHub
│
├── src/test/java
│   ├── pageObjects
│   │   ├── BasePage.java
│   │   ├── HomePage.java
│   │   ├── ProductPage.java
│   │   └── CartPage.java
│   │
│   ├── testBase
│   │   └── BaseClass.java
│   │
│   ├── testCases
│   │   ├── LaunchApp.java
│   │   ├── LetsShop.java
│   │   ├── ShopSelectingUnitedStates.java
│   │   ├── AddToCart.java
│   │   ├── ValidateToastMessage.java
│   │   └── TermsAndConditions.java
│   │
│   └── utilities
│       └── ExtentReportListener.java
│
├── src/test/resources
│   └── testng.xml
│
├── pom.xml
└── README.md
🧩 Design Pattern – Page Object Model
The framework implements the Page Object Model design pattern.

Each screen of the mobile application is represented by a separate Java class.

Benefits:

Reduces code duplication
Improves code maintainability
Separates test logic from page logic
Simplifies locator management
Encourages reusable methods
Page Objects
BasePage

Contains reusable methods for mobile interactions.
Handles scrolling and scrolling with clicking.
Supports Android Back navigation.
Provides context-switching functionality.
HomePage

Enters the user name.
Selects the country.
Clicks the Let's Shop button.
ProductPage

Scrolls through available products.
Selects products.
Adds products to the shopping cart.
Navigates to the cart.
CartPage

Verifies products in the cart.
Handles terms and conditions.
Performs long-press operations.
Proceeds to checkout.
🧪 Automated Test Scenarios
Test Case	Description
LaunchApp	Validates successful application launch
ShopSelectingUnitedStates	Selects United States and navigates to the product screen
LetsShop	Validates product screen navigation
AddToCart	Adds a product to the cart and validates the product
ValidateToastMessage	Validates toast message behavior
TermsAndConditions	Validates the terms and conditions dialog
🔄 Parallel Test Execution
The framework supports parallel execution across multiple Android emulators using TestNG.

Emulator Configuration
Emulator	UDID	System Port
Emulator 1	emulator-5554	8200
Emulator 2	emulator-5558	8201
Each emulator uses a unique UDID and system port to support independent parallel execution.

⚙️ Prerequisites
Install the following tools before running the framework:

Java JDK 21
Maven
Node.js and npm
Appium Server
Android Studio
Android SDK
Android Emulator
Eclipse IDE
Appium UiAutomator2 Driver
📥 Installation and Setup
1. Clone the Repository
git clone https://github.com/BugHound-mp/EcommerceMobileHub.git

2. Import the Project into Eclipse
Open Eclipse.
Select File → Import.
Select Existing Maven Projects.
Browse to the cloned project folder.
Click Finish.
3. Install Maven Dependencies
mvn clean install

4. Install Appium
npm install -g appium

5. Install UiAutomator2 Driver
appium driver install uiautomator2

6. Start Appium Server
appium

Default Appium server URL:

http://127.0.0.1:4723
7. Start Android Emulators
Verify connected devices:

adb devices

Ensure both Android emulators are running before executing parallel tests.

▶️ Test Execution
Run Tests from Eclipse
Open the project in Eclipse.
Locate the TestNG XML suite file.
Right-click the XML file.
Select Run As → TestNG Suite.
Run Tests Using Maven
mvn clean test

Maven execution may require configuring the TestNG suite XML file in the Maven Surefire Plugin.

📊 Test Reporting
The framework integrates ExtentReports for test execution reporting.

Reports provide information about:

Test execution status
Passed test cases
Failed test cases
Test execution details
Test results
The report generation and output location depend on the configuration implemented in ExtentReportListener.java.

🔧 Maven Dependencies
The project uses the following major dependencies:

Appium Java Client
Selenium Java
TestNG
ExtentReports
All dependencies are managed through the pom.xml file.

🐞 Troubleshooting
Appium Server Not Running

Ensure the Appium server is running:

appium

Emulator Not Detected

Verify connected devices:

adb devices

Parallel Execution Issues

Ensure each emulator has a unique UDID and system port.

Element Not Found

Check:

Locator accuracy
Application screen state
Scroll position
Appium Inspector hierarchy
Synchronization and wait strategies
🔮 Future Enhancements
Screenshot capture on test failure
Improved exception handling
Advanced synchronization strategies
Retry mechanism for failed tests
CI/CD integration
Jenkins integration
GitHub Actions integration
Allure reporting
Logging framework
Test execution dashboards
👩‍💻 Author
EcommerceMobileHub

Android Mobile Automation Framework developed using Java, Appium, TestNG, Maven, and Selenium.
