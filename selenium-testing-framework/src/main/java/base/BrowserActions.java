package base;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class BrowserActions {
    private WebDriver driver;
    private int defaultTimeout = 10;
    private int retryCount = 3;

    public BrowserActions(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement waitForElementVisible(By locator, int timeout) {
        return new WebDriverWait(driver, Duration.ofSeconds(timeout))
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement waitForElementClickable(By locator, int timeout) {
        return new WebDriverWait(driver, Duration.ofSeconds(timeout))
                .until(ExpectedConditions.elementToBeClickable(locator));
    }

    public WebElement waitForElementPresent(By locator, int timeout) {
        return new WebDriverWait(driver, Duration.ofSeconds(timeout))
                .until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    public void click(By locator) {
        int attempts = 0;
        while (attempts < retryCount) {
            try {
                waitForElementClickable(locator, defaultTimeout).click();
                return;
            } catch (StaleElementReferenceException | ElementClickInterceptedException | TimeoutException e) {
                attempts++;
                if (attempts == retryCount) throw e;
            }
        }
    }

    public void type(By locator, String text) {
        int attempts = 0;
        while (attempts < retryCount) {
            try {
                WebElement el = waitForElementVisible(locator, defaultTimeout);
                el.clear();
                el.sendKeys(text);
                return;
            } catch (StaleElementReferenceException | TimeoutException e) {
                attempts++;
                if (attempts == retryCount) throw e;
            }
        }
    }

    public String getText(By locator) {
        return waitForElementVisible(locator, defaultTimeout).getText();
    }

    public boolean isElementDisplayed(By locator) {
        try {
            return waitForElementVisible(locator, defaultTimeout).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void waitForElementInvisible(By locator, int timeout) {
        new WebDriverWait(driver, Duration.ofSeconds(timeout))
                .until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    public void setDefaultTimeout(int timeout) {
        this.defaultTimeout = timeout;
    }

    public void setRetryCount(int retryCount) {
        this.retryCount = retryCount;
    }
}
