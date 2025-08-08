package base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import config.ConfigReader;
import factory.BrowserFactory;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Properties;

public class BaseTest {
    public WebDriver driver;
    public Properties prop;
    public static ExtentReports extent;
    public static ExtentTest test;

    @BeforeSuite
    public void setUpReport() {
        ExtentSparkReporter reporter = new ExtentSparkReporter("reports/extent-report.html");
        extent = new ExtentReports();
        extent.attachReporter(reporter);
    }

    @BeforeClass
    public void setup() {
        prop = ConfigReader.initProperties();
        driver = BrowserFactory.initBrowser(prop.getProperty("browser"));
        driver.get(prop.getProperty("url"));
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }

    @AfterSuite
    public void flushReport() {
        extent.flush();
    }
    
  public void getDriver() {
		if (driver == null) {
			throw new NoSuchElementException("WebDriver is not initialized. Please check the setup.");
		}
	}
  
  public long calculateDateDifferenceInDays(String date1, String date2) {
	    // Define the date format (assuming input format is "yyyy-MM-dd")
	    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
	    
	    // Convert string dates to LocalDate objects
	    LocalDate startDate = LocalDate.parse(date1, formatter);
	    LocalDate endDate = LocalDate.parse(date2, formatter);
	    
	    // Calculate the absolute difference in days and return it
	    return Math.abs(ChronoUnit.DAYS.between(startDate, endDate));
	}


}
