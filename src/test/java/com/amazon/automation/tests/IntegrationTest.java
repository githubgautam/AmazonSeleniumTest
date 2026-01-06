package com.amazon.automation.tests;

import com.amazon.automation.base.BaseTest;
import com.amazon.automation.pages.HomePage;
import com.amazon.automation.pages.SearchResultsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Integration tests demonstrating end-to-end scenarios
 * Shows real-world user workflows on Amazon
 */
public class IntegrationTest extends BaseTest {
    
    @Test(priority = 1, description = "End-to-end test: Search and view product details")
    public void testSearchAndViewProduct() {
        logger.info("Starting integration test: Search and view product");
        
        // Step 1: Navigate to homepage
        navigateToHomePage();
        HomePage homePage = new HomePage(driver);
        
        Assert.assertTrue(homePage.isHomePageLoaded(), 
            "Homepage should load successfully");
        
        // Step 2: Perform search
        String searchTerm = "wireless earbuds";
        SearchResultsPage resultsPage = homePage.searchFor(searchTerm);
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        Assert.assertTrue(resultsPage.areResultsDisplayed(), 
            "Search results should be displayed");
        
        // Step 3: Verify results count
        int resultsCount = resultsPage.getResultsCount();
        logger.info("Total results found: " + resultsCount);
        Assert.assertTrue(resultsCount > 0, 
            "Should have search results");
        
        // Step 4: Click on first product
        var productPage = resultsPage.clickFirstProduct();
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Step 5: Verify product details are displayed
        String productTitle = productPage.getProductTitle();
        Assert.assertFalse(productTitle.isEmpty(), 
            "Product title should be visible");
        
        logger.info("Successfully viewed product: " + productTitle);
        logger.info("Integration test passed: Complete user flow executed");
    }
    
    @Test(priority = 2, description = "Test navigation across multiple pages")
    public void testMultiPageNavigation() {
        logger.info("Starting integration test: Multi-page navigation");
        
        // Navigate to homepage
        navigateToHomePage();
        HomePage homePage = new HomePage(driver);
        
        // Click Best Sellers
        homePage.clickBestSellers();
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("bestsellers") || currentUrl.contains("best-sellers"),
            "Should navigate to Best Sellers page");
        
        // Navigate back
        driver.navigate().back();
        
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Verify we're back on homepage
        homePage = new HomePage(driver);
        Assert.assertTrue(homePage.isHomePageLoaded(), 
            "Should return to homepage");
        
        logger.info("Integration test passed: Multi-page navigation works");
    }
    
    @Test(priority = 3, description = "Test search with different keywords")
    public void testSearchVariations() {
        logger.info("Starting integration test: Search variations");
        
        navigateToHomePage();
        HomePage homePage = new HomePage(driver);
        
        String[] keywords = {"laptop", "phone", "tablet"};
        
        for (String keyword : keywords) {
            logger.info("Testing search with keyword: " + keyword);
            
            SearchResultsPage resultsPage = homePage.searchFor(keyword);
            
            try {
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            
            // Verify results
            Assert.assertTrue(resultsPage.areResultsDisplayed(), 
                "Results should be displayed for: " + keyword);
            
            int count = resultsPage.getResultsCount();
            logger.info("Found " + count + " results for: " + keyword);
            
            // Go back to homepage for next search
            driver.navigate().to(BASE_URL);
            homePage = new HomePage(driver);
            
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        
        logger.info("Integration test passed: Search variations work correctly");
    }
}
