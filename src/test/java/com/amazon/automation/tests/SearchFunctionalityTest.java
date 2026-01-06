package com.amazon.automation.tests;

import com.amazon.automation.base.BaseTest;
import com.amazon.automation.pages.HomePage;
import com.amazon.automation.pages.SearchResultsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test cases for Amazon Search functionality
 * Demonstrates search operations, filters, and result validation
 */
public class SearchFunctionalityTest extends BaseTest {
    
    @Test(priority = 1, description = "Verify basic search functionality")
    public void testBasicSearch() {
        logger.info("Starting test: Basic search functionality");
        
        navigateToHomePage();
        HomePage homePage = new HomePage(driver);
        
        String searchTerm = "wireless mouse";
        SearchResultsPage resultsPage = homePage.searchFor(searchTerm);
        
        // Wait for results to load
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Verify results are displayed
        Assert.assertTrue(resultsPage.areResultsDisplayed(), 
            "Search results should be displayed");
        
        // Verify results count is greater than 0
        int resultsCount = resultsPage.getResultsCount();
        Assert.assertTrue(resultsCount > 0, 
            "Should have at least one search result");
        
        logger.info("Found " + resultsCount + " search results");
        logger.info("Test passed: Basic search works correctly");
    }
    
    @Test(priority = 2, description = "Verify search with category selection")
    public void testSearchWithCategory() {
        logger.info("Starting test: Search with category");
        
        navigateToHomePage();
        HomePage homePage = new HomePage(driver);
        
        String searchTerm = "headphones";
        String category = "Electronics";
        
        SearchResultsPage resultsPage = homePage.searchWithCategory(searchTerm, category);
        
        // Wait for results
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Verify results are displayed
        Assert.assertTrue(resultsPage.areResultsDisplayed(), 
            "Search results should be displayed for category search");
        
        logger.info("Test passed: Search with category works");
    }
    
    @Test(priority = 3, description = "Verify product titles are displayed in results")
    public void testProductTitlesDisplay() {
        logger.info("Starting test: Product titles display");
        
        navigateToHomePage();
        HomePage homePage = new HomePage(driver);
        
        SearchResultsPage resultsPage = homePage.searchFor("keyboard");
        
        // Wait for results
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Get first product title
        String firstProductTitle = resultsPage.getFirstProductTitle();
        Assert.assertFalse(firstProductTitle.isEmpty(), 
            "First product title should not be empty");
        
        logger.info("First product title: " + firstProductTitle);
        logger.info("Test passed: Product titles are displayed");
    }
    
    @Test(priority = 4, description = "Verify search results count display")
    public void testResultsCountDisplay() {
        logger.info("Starting test: Results count display");
        
        navigateToHomePage();
        HomePage homePage = new HomePage(driver);
        
        SearchResultsPage resultsPage = homePage.searchFor("laptop");
        
        // Wait for results
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Get results count text
        String resultsCountText = resultsPage.getResultsCountText();
        logger.info("Results count text: " + resultsCountText);
        
        // Verify count is displayed
        Assert.assertNotNull(resultsCountText, 
            "Results count should be displayed");
        
        logger.info("Test passed: Results count is displayed");
    }
    
    @Test(priority = 5, description = "Verify sponsored results presence")
    public void testSponsoredResultsPresence() {
        logger.info("Starting test: Sponsored results presence");
        
        navigateToHomePage();
        HomePage homePage = new HomePage(driver);
        
        SearchResultsPage resultsPage = homePage.searchFor("smartphone");
        
        // Wait for results
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Check for sponsored results (they may or may not be present)
        boolean sponsoredPresent = resultsPage.areSponsoredResultsPresent();
        logger.info("Sponsored results present: " + sponsoredPresent);
        
        // This is informational - not failing the test
        logger.info("Test passed: Checked for sponsored results");
    }
    
    @Test(priority = 6, description = "Verify multiple searches work correctly")
    public void testMultipleSearches() {
        logger.info("Starting test: Multiple searches");
        
        navigateToHomePage();
        HomePage homePage = new HomePage(driver);
        
        String[] searchTerms = {"tablet", "monitor", "webcam"};
        
        for (String term : searchTerms) {
            logger.info("Searching for: " + term);
            
            SearchResultsPage resultsPage = homePage.searchFor(term);
            
            try {
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            
            Assert.assertTrue(resultsPage.areResultsDisplayed(), 
                "Results should be displayed for: " + term);
            
            // Navigate back to home
            driver.navigate().back();
            homePage = new HomePage(driver);
            
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        
        logger.info("Test passed: Multiple searches work correctly");
    }
}
