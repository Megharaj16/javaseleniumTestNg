package pages;

import java.time.Duration;
import java.time.temporal.ChronoUnit;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

import base.BaseTest;

public class SearchPage {
	
	 WebDriver driver;

	    // Locators
	    By searchbox = By.xpath("//input[@class=\"searchField\"]");
	    By acceptCookies = By.xpath("//button[text()='I have read and agree to the terms']");
	    By firstoption = By.xpath("(//ul[@class=\"associations flex column\"]/li)[1]");
	    By alloptions = By.xpath("(//li[@class=\"result card container showButtonsOnHover\"]//table)");
	    By totaltables = By.xpath("//li[@class=\"result card container showButtonsOnHover\"]");


	    // Constructor
	    public SearchPage(WebDriver driver) {
	        this.driver = driver;
	        driver.manage().window().maximize();
	        driver.manage().deleteAllCookies(); 
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    }
	    
	    public void enterSearchTerm(String searchTerm) {
	        driver.findElement(searchbox).sendKeys(searchTerm);
	    }
	    
	    public void acceptCookiesIfVisible() {
	        try {
	            WebElement cookieButton = driver.findElement(acceptCookies);
	            if (cookieButton.isDisplayed()) {
	                cookieButton.click();
	            }
	        } catch (Exception e) {
	            System.out.println("Cookie banner not displayed.");
	        }
	    }
	    
	    public void clearandenterSearchTerm(String searchTerm) {
	        WebElement searchBoxElement = driver.findElement(searchbox);
	        searchBoxElement.clear();
	        searchBoxElement.sendKeys(searchTerm);
	    }
	    
	    public void selectFirstOption() {
	        try {
	            WebElement firstOptionElement = driver.findElement(firstoption);
	            if (firstOptionElement.isDisplayed()) {
	                firstOptionElement.click();
	                
	            }
	        } catch (Exception e) {
	            System.out.println("First option not available.");
	        }
	    }
	    
	    public void selecttablewhichhaveallthreedates() {
	    
	    	List<WebElement> tables = driver.findElements(totaltables);
	    	int totalTablesCount = tables.size();
	        
	        for (int i = 1; i <=totalTablesCount ; i++) {
	            try {
	       
	            	String rowXPath = "(//li[@class='result card container showButtonsOnHover']//table)[" + i + "]/tr";
	            
	                Actions actions = new Actions(driver);
	                actions.moveToElement(driver.findElement(By.xpath(rowXPath))).perform();
	             
	                List<WebElement> rows = driver.findElements(By.xpath(rowXPath));
	               // System.out.println("Number of rows in the table: " + rows.size());
	                if (rows.size() >= 6) {
	                    String pubDateXPath =rowXPath + "[3]//td[2]";
	                    String filingdate = rowXPath + "[3]/td[2]";
	                    String grantdate = rowXPath + "[4]/td[2]";
	                    WebElement publicationDateElement = driver.findElement(By.xpath(pubDateXPath));
	                    WebElement filingDateElement = driver.findElement(By.xpath(filingdate));
	                    WebElement grantDateElement = driver.findElement(By.xpath(grantdate));
	                    String publicationDate = publicationDateElement.getText().split(" ")[0];
	                    String filingDate = filingDateElement.getText().split(" ")[0];
	                    String grantDate = grantDateElement.getText().split(" ")[0];
	                    System.out.println("Filing date: "+filingDate);
	                    System.out.println("Grant date: "+grantDate);
	                    System.out.println("Publication date: "+publicationDate);
	                    BaseTest baseTest = new BaseTest();
	                    Long publicationandgrant = baseTest.calculateDateDifferenceInDays(publicationDate, grantDate);
	                    System.out.println("Difference between publication date and grant date are  " + publicationandgrant + " days");
	                	Long filingandgrant = baseTest.calculateDateDifferenceInDays(filingDate, grantDate);
	                	System.out.println("Difference between filing date and grant date are  " + filingandgrant + " days");
	                    break; 
	                }

	            } catch (Exception e) {
	                System.out.println("Iteration " + i + ": Error - " + e.getMessage());
	            }
	        }

	       
	    }

	    
	    
	    

	   

}
