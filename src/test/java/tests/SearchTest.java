package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.SearchPage;
import java.util.Properties;

public class SearchTest extends BaseTest {
	
	
	
	@Test
	public void testsearchfunctionality() {
		test = extent.createTest("Search Functionality Test");

		SearchPage searchPage = new SearchPage(driver);
		searchPage.enterSearchTerm(prop.getProperty("searchTerm"));
		searchPage.acceptCookiesIfVisible();
		searchPage.clearandenterSearchTerm(prop.getProperty("searchTerm"));
		searchPage.selectFirstOption();
		searchPage.selecttablewhichhaveallthreedates();
		
		test.pass("Search functionality test passed successfully.");
		
		
	}
}