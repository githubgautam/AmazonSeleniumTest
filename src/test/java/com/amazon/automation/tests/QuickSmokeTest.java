package com.amazon.automation.tests;

import com.amazon.automation.base.BaseTest;
import com.amazon.automation.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Simple test for quick HTML report generation
 */
public class QuickSmokeTest extends BaseTest {
    
    @Test(priority = 1, description = "Quick smoke test - Verify Amazon homepage loads")
    public void testQuickSmoke() {
        logger.info("Starting quick smoke test");
        
        navigateToHomePage();
        HomePage homePage = new HomePage(driver);
        
        // Verify page title
        String pageTitle = homePage.getPageTitle();
        Assert.assertTrue(pageTitle.contains("Amazon"), 
            "Page title should contain 'Amazon'");
        
        // Verify logo is displayed
        Assert.assertTrue(homePage.isLogoDisplayed(), 
            "Amazon logo should be displayed");
        
        logger.info("Quick smoke test passed");
    }
}
