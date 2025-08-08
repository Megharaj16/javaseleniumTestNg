package factory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BrowserFactory {
    public static WebDriver initBrowser(String browserName) {
        WebDriver driver = null;

        if (browserName.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        } else if (browserName.equalsIgnoreCase("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
        } else {
            throw new RuntimeException("Unsupported browser: " + browserName);
        }

        driver.manage().window().maximize();
        return driver;
    }
}
// This class is responsible for initializing the WebDriver based on the specified browser name.
// It uses WebDriverManager to manage the browser drivers automatically.
// The `initBrowser` method takes a string parameter representing the browser name and returns an instance of WebDriver.
