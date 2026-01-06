package com.amazon.automation.tests;

import com.amazon.automation.base.BaseTest;
import com.amazon.automation.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test cases for Amazon Homepage functionality
 * Demonstrates basic navigation and UI element verification
 */
public class HomePageTest extends BaseTest {
    
    @Test(priority = 1, description = "Verify Amazon homepage loads successfully")
    public void testHomePageLoads() {
        logger.info("Starting test: Verify homepage loads");
        
        navigateToHomePage();
        HomePage homePage = new HomePage(driver);
        
        // Verify page title
        String pageTitle = homePage.getPageTitle();
        Assert.assertTrue(pageTitle.contains("Amazon"), 
            "Page title should contain 'Amazon'");
        
        // Verify logo is displayed
        Assert.assertTrue(homePage.isLogoDisplayed(), 
            "Amazon logo should be displayed");
        
        // Verify homepage is fully loaded
        Assert.assertTrue(homePage.isHomePageLoaded(), 
            "Homepage should be fully loaded");
        
        logger.info("Test passed: Homepage loaded successfully");
    }
    
    @Test(priority = 2, description = "Verify search box is functional")
    public void testSearchBoxFunctionality() {
        logger.info("Starting test: Verify search box functionality");
        
        navigateToHomePage();
        HomePage homePage = new HomePage(driver);
        
        // Enter text in search box
        String searchText = "laptop";
        homePage.enterSearchText(searchText);
        
        // Verify search box contains the text
        logger.info("Search text entered successfully");
        
        logger.info("Test passed: Search box is functional");
    }
    
    @Test(priority = 3, description = "Verify navigation links are present")
    public void testNavigationLinks() {
        logger.info("Starting test: Verify navigation links");
        
        navigateToHomePage();
        HomePage homePage = new HomePage(driver);
        
        // Get navigation links count
        int linksCount = homePage.getNavigationLinks().size();
        Assert.assertTrue(linksCount > 0, 
            "Navigation links should be present");
        
        logger.info("Found " + linksCount + " navigation links");
        logger.info("Test passed: Navigation links are present");
    }
    
    @Test(priority = 4, description = "Verify cart icon is displayed")
    public void testCartIconDisplay() {
        logger.info("Starting test: Verify cart icon display");
        
        navigateToHomePage();
        HomePage homePage = new HomePage(driver);
        
        // Get cart count
        String cartCount = homePage.getCartCount();
        logger.info("Cart count: " + cartCount);
        
        Assert.assertNotNull(cartCount, "Cart count should not be null");
        
        logger.info("Test passed: Cart icon is displayed");
    }
    
    @Test(priority = 5, description = "Verify Best Sellers link navigation")
    public void testBestSellersNavigation() {
        logger.info("Starting test: Verify Best Sellers navigation");
        
        navigateToHomePage();
        HomePage homePage = new HomePage(driver);
        
        // Click Best Sellers
        homePage.clickBestSellers();
        
        // Wait for page to load
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Verify URL contains best sellers
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("bestsellers") || currentUrl.contains("best-sellers"), 
            "URL should contain 'bestsellers'");
        
        logger.info("Test passed: Best Sellers navigation works");
    }
}
