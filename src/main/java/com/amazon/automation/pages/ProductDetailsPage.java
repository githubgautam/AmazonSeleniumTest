package com.amazon.automation.pages;

import com.amazon.automation.utils.TestUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

/**
 * Page Object for Amazon Product Details Page
 */
public class ProductDetailsPage extends BasePage {
    
    @FindBy(id = "productTitle")
    private WebElement productTitle;
    
    @FindBy(css = "span.a-price.aok-align-center span.a-offscreen")
    private WebElement productPrice;
    
    @FindBy(id = "add-to-cart-button")
    private WebElement addToCartButton;
    
    @FindBy(id = "buy-now-button")
    private WebElement buyNowButton;
    
    @FindBy(xpath = "//span[@id='acrPopover']")
    private WebElement productRating;
    
    @FindBy(id = "acrCustomerReviewText")
    private WebElement reviewCount;
    
    @FindBy(id = "availability")
    private WebElement availabilityInfo;
    
    @FindBy(xpath = "//div[@id='detailBullets_feature_div']//ul/li")
    private List<WebElement> productDetails;
    
    @FindBy(id = "productDescription")
    private WebElement productDescription;
    
    @FindBy(xpath = "//div[@id='imageBlock']//img[@id='landingImage']")
    private WebElement mainProductImage;
    
    @FindBy(css = "#altImages ul li.imageThumbnail")
    private List<WebElement> thumbnailImages;
    
    @FindBy(id = "quantity")
    private WebElement quantityDropdown;
    
    // Dynamic locators
    private final By breadcrumbs = By.cssSelector("#wayfinding-breadcrumbs_feature_div ul li");
    private final By customerReviews = By.cssSelector("div[data-hook='review']");
    
    public ProductDetailsPage(WebDriver driver) {
        super(driver);
    }
    
    /**
     * Get product title
     */
    public String getProductTitle() {
        TestUtils.waitForElementToBeVisible(driver, By.id("productTitle"), 10);
        return productTitle.getText().trim();
    }
    
    /**
     * Get product price
     */
    public String getProductPrice() {
        try {
            return productPrice.getText();
        } catch (Exception e) {
            logger.error("Could not get product price", e);
            return "Price not available";
        }
    }
    
    /**
     * Get product rating
     */
    public String getProductRating() {
        try {
            return productRating.getAttribute("title");
        } catch (Exception e) {
            logger.error("Could not get product rating", e);
            return "";
        }
    }
    
    /**
     * Get review count
     */
    public String getReviewCount() {
        try {
            return reviewCount.getText();
        } catch (Exception e) {
            logger.error("Could not get review count", e);
            return "0";
        }
    }
    
    /**
     * Check if product is available
     */
    public boolean isProductAvailable() {
        try {
            String availabilityText = availabilityInfo.getText().toLowerCase();
            return availabilityText.contains("in stock") || availabilityText.contains("available");
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Click Add to Cart button
     */
    public void clickAddToCart() {
        logger.info("Clicking Add to Cart button");
        TestUtils.waitForElementToBeClickable(driver, By.id("add-to-cart-button"), 10);
        addToCartButton.click();
    }
    
    /**
     * Check if Add to Cart button is displayed
     */
    public boolean isAddToCartButtonDisplayed() {
        try {
            return addToCartButton.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Check if Buy Now button is displayed
     */
    public boolean isBuyNowButtonDisplayed() {
        try {
            return buyNowButton.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Get product details
     */
    public List<WebElement> getProductDetails() {
        return productDetails;
    }
    
    /**
     * Get product description
     */
    public String getProductDescription() {
        try {
            TestUtils.scrollToElement(driver, productDescription);
            return productDescription.getText();
        } catch (Exception e) {
            logger.error("Could not get product description", e);
            return "";
        }
    }
    
    /**
     * Check if main image is displayed
     */
    public boolean isMainImageDisplayed() {
        try {
            return mainProductImage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Get count of thumbnail images
     */
    public int getThumbnailCount() {
        return thumbnailImages.size();
    }
    
    /**
     * Click thumbnail image by index
     */
    public void clickThumbnailImage(int index) {
        if (index < thumbnailImages.size()) {
            logger.info("Clicking thumbnail image at index: " + index);
            thumbnailImages.get(index).click();
        }
    }
    
    /**
     * Get breadcrumbs
     */
    public List<WebElement> getBreadcrumbs() {
        return driver.findElements(breadcrumbs);
    }
    
    /**
     * Scroll to customer reviews section
     */
    public void scrollToReviews() {
        try {
            WebElement reviewsSection = driver.findElement(By.id("reviewsMedley"));
            TestUtils.scrollToElement(driver, reviewsSection);
        } catch (Exception e) {
            logger.error("Could not scroll to reviews", e);
        }
    }
    
    /**
     * Get count of visible customer reviews
     */
    public int getVisibleReviewsCount() {
        try {
            scrollToReviews();
            return driver.findElements(customerReviews).size();
        } catch (Exception e) {
            return 0;
        }
    }
}
