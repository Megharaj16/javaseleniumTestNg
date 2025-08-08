# Selenium TestNG Automation Framework

This is a Java-based Selenium automation framework using TestNG, Page Object Model (POM), and ExtentReports for web application testing.

## Features
- Selenium WebDriver for browser automation
- TestNG for test management
- Page Object Model (POM) for maintainable code
- ExtentReports for detailed test reports
- Configurable via `config.properties`

## Prerequisites
- Java JDK 8 or higher
- Maven
- ChromeDriver/GeckoDriver (as per your browser)

## Installation & Setup

1. **Clone the repository**
   ```sh
   git clone <repository-url>
   cd "Java selenium testng"
   ```

2. **Install dependencies**
   ```sh
   mvn clean install
   ```

3. **Configure properties**
   - Edit `src/main/resources/config.properties` to set browser, base URL, etc.

4. **Set up WebDriver**
   - Download the appropriate WebDriver (e.g., ChromeDriver) and add it to your system PATH, or specify its path in the config file if supported.

## Running Tests

Run all tests using Maven:
```sh
mvn test
```

Or run a specific test class:
```sh
mvn -Dtest=SearchTest test
```

## Reports
- After test execution, an ExtentReport is generated at `reports/extent-report.html`.

## Project Structure
- `src/main/java/` - Main source code (pages, base, config, factory)
- `src/test/java/` - Test classes
- `src/main/resources/` - Configuration files
- `reports/` - Test reports

## Contributing
Pull requests are welcome. For major changes, please open an issue first to discuss what you would like to change.

## License
This project is licensed under the MIT License.
