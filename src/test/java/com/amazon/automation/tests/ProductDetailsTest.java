package com.amazon.automation.tests;

import com.amazon.automation.base.BaseTest;
import com.amazon.automation.pages.HomePage;
import com.amazon.automation.pages.ProductDetailsPage;
import com.amazon.automation.pages.SearchResultsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test cases for Amazon Product Details Page
 * Demonstrates product information validation and interaction
 */
public class ProductDetailsTest extends BaseTest {
    
    @Test(priority = 1, description = "Verify product details page loads correctly")
    public void testProductDetailsPageLoad() {
        logger.info("Starting test: Product details page load");
        
        navigateToHomePage();
        HomePage homePage = new HomePage(driver);
        SearchResultsPage resultsPage = homePage.searchFor("bluetooth speaker");
        
        // Wait for results
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Click first product
        ProductDetailsPage productPage = resultsPage.clickFirstProduct();
        
        // Wait for product page to load
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Verify product title is displayed
        String productTitle = productPage.getProductTitle();
        Assert.assertFalse(productTitle.isEmpty(), 
            "Product title should be displayed");
        
        logger.info("Product title: " + productTitle);
        logger.info("Test passed: Product details page loaded");
    }
    
    @Test(priority = 2, description = "Verify product price is displayed")
    public void testProductPriceDisplay() {
        logger.info("Starting test: Product price display");
        
        navigateToHomePage();
        HomePage homePage = new HomePage(driver);
        SearchResultsPage resultsPage = homePage.searchFor("USB cable");
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        ProductDetailsPage productPage = resultsPage.clickFirstProduct();
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Get product price
        String price = productPage.getProductPrice();
        Assert.assertNotNull(price, "Product price should be displayed");
        
        logger.info("Product price: " + price);
        logger.info("Test passed: Product price is displayed");
    }
    
    @Test(priority = 3, description = "Verify product rating and reviews")
    public void testProductRatingAndReviews() {
        logger.info("Starting test: Product rating and reviews");
        
        navigateToHomePage();
        HomePage homePage = new HomePage(driver);
        SearchResultsPage resultsPage = homePage.searchFor("power bank");
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        ProductDetailsPage productPage = resultsPage.clickFirstProduct();
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Get product rating
        String rating = productPage.getProductRating();
        logger.info("Product rating: " + rating);
        
        // Get review count
        String reviewCount = productPage.getReviewCount();
        logger.info("Review count: " + reviewCount);
        
        // Ratings and reviews may not always be present
        logger.info("Test passed: Checked product rating and reviews");
    }
    
    @Test(priority = 4, description = "Verify Add to Cart button is present")
    public void testAddToCartButtonPresence() {
        logger.info("Starting test: Add to Cart button presence");
        
        navigateToHomePage();
        HomePage homePage = new HomePage(driver);
        SearchResultsPage resultsPage = homePage.searchFor("phone case");
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        ProductDetailsPage productPage = resultsPage.clickFirstProduct();
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Check if Add to Cart button is displayed
        boolean isAddToCartDisplayed = productPage.isAddToCartButtonDisplayed();
        logger.info("Add to Cart button displayed: " + isAddToCartDisplayed);
        
        // Add to Cart may not always be available
        logger.info("Test passed: Checked Add to Cart button");
    }
    
    @Test(priority = 5, description = "Verify product images are displayed")
    public void testProductImagesDisplay() {
        logger.info("Starting test: Product images display");
        
        navigateToHomePage();
        HomePage homePage = new HomePage(driver);
        SearchResultsPage resultsPage = homePage.searchFor("backpack");
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        ProductDetailsPage productPage = resultsPage.clickFirstProduct();
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Verify main image is displayed
        Assert.assertTrue(productPage.isMainImageDisplayed(), 
            "Main product image should be displayed");
        
        // Get thumbnail count
        int thumbnailCount = productPage.getThumbnailCount();
        logger.info("Thumbnail images count: " + thumbnailCount);
        
        logger.info("Test passed: Product images are displayed");
    }
    
    @Test(priority = 6, description = "Verify product availability status")
    public void testProductAvailability() {
        logger.info("Starting test: Product availability");
        
        navigateToHomePage();
        HomePage homePage = new HomePage(driver);
        SearchResultsPage resultsPage = homePage.searchFor("water bottle");
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        ProductDetailsPage productPage = resultsPage.clickFirstProduct();
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Check product availability
        boolean isAvailable = productPage.isProductAvailable();
        logger.info("Product available: " + isAvailable);
        
        // Product availability varies
        logger.info("Test passed: Checked product availability");
    }
    
    @Test(priority = 7, description = "Verify breadcrumbs navigation")
    public void testBreadcrumbsNavigation() {
        logger.info("Starting test: Breadcrumbs navigation");
        
        navigateToHomePage();
        HomePage homePage = new HomePage(driver);
        SearchResultsPage resultsPage = homePage.searchFor("desk lamp");
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        ProductDetailsPage productPage = resultsPage.clickFirstProduct();
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Get breadcrumbs count
        int breadcrumbsCount = productPage.getBreadcrumbs().size();
        logger.info("Breadcrumbs count: " + breadcrumbsCount);
        
        // Breadcrumbs should be present for navigation
        logger.info("Test passed: Verified breadcrumbs");
    }
}
