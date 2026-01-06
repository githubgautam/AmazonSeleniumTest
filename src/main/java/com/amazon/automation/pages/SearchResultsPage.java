package com.amazon.automation.pages;

import com.amazon.automation.utils.TestUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

/**
 * Page Object for Amazon Search Results Page
 */
public class SearchResultsPage extends BasePage {
    
    @FindBy(xpath = "//span[@class='a-color-state a-text-bold']")
    private WebElement searchTerm;
    
    @FindBy(css = "div[data-component-type='s-search-result']")
    private List<WebElement> searchResults;
    
    @FindBy(xpath = "//span[contains(@class, 's-pagination-item s-pagination-selected')]")
    private WebElement currentPageNumber;
    
    @FindBy(css = "span.s-pagination-item.s-pagination-next")
    private WebElement nextPageButton;
    
    @FindBy(id = "s-result-sort-select")
    private WebElement sortDropdown;
    
    // Filter elements
    @FindBy(id = "priceRefinements")
    private WebElement priceFilters;
    
    @FindBy(id = "reviewsRefinements")
    private WebElement reviewFilters;
    
    // Dynamic locators
    private final By productTitles = By.cssSelector("h2.a-size-mini span");
    private final By productPrices = By.cssSelector("span.a-price-whole");
    private final By productRatings = By.cssSelector("span.a-icon-alt");
    private final By sponsoredLabels = By.xpath("//span[contains(text(), 'Sponsored')]");
    
    public SearchResultsPage(WebDriver driver) {
        super(driver);
    }
    
    /**
     * Get search term displayed on page
     */
    public String getSearchTerm() {
        try {
            return searchTerm.getText();
        } catch (Exception e) {
            logger.error("Could not get search term", e);
            return "";
        }
    }
    
    /**
     * Get count of search results
     */
    public int getResultsCount() {
        return searchResults.size();
    }
    
    /**
     * Check if results are displayed
     */
    public boolean areResultsDisplayed() {
        return !searchResults.isEmpty();
    }
    
    /**
     * Get all product titles
     */
    public List<WebElement> getProductTitles() {
        return driver.findElements(productTitles);
    }
    
    /**
     * Get first product title
     */
    public String getFirstProductTitle() {
        List<WebElement> titles = getProductTitles();
        if (!titles.isEmpty()) {
            return titles.get(0).getText();
        }
        return "";
    }
    
    /**
     * Click on product by index
     */
    public ProductDetailsPage clickProduct(int index) {
        logger.info("Clicking product at index: " + index);
        List<WebElement> titles = getProductTitles();
        if (index < titles.size()) {
            titles.get(index).click();
        }
        return new ProductDetailsPage(driver);
    }
    
    /**
     * Click on first product
     */
    public ProductDetailsPage clickFirstProduct() {
        return clickProduct(0);
    }
    
    /**
     * Get all product prices
     */
    public List<WebElement> getProductPrices() {
        return driver.findElements(productPrices);
    }
    
    /**
     * Get current page number
     */
    public String getCurrentPageNumber() {
        try {
            return currentPageNumber.getText();
        } catch (Exception e) {
            return "1";
        }
    }
    
    /**
     * Click next page
     */
    public void clickNextPage() {
        logger.info("Clicking next page");
        if (nextPageButton.isDisplayed()) {
            TestUtils.scrollToElement(driver, nextPageButton);
            nextPageButton.click();
        }
    }
    
    /**
     * Check if sponsored results are present
     */
    public boolean areSponsoredResultsPresent() {
        List<WebElement> sponsored = driver.findElements(sponsoredLabels);
        return !sponsored.isEmpty();
    }
    
    /**
     * Apply price filter by clicking a price range
     */
    public void applyPriceFilter(String priceRange) {
        logger.info("Applying price filter: " + priceRange);
        try {
            WebElement priceFilterLink = driver.findElement(
                By.xpath("//a[contains(@aria-label, '" + priceRange + "')]")
            );
            TestUtils.scrollToElement(driver, priceFilterLink);
            priceFilterLink.click();
        } catch (Exception e) {
            logger.error("Could not apply price filter", e);
        }
    }
    
    /**
     * Apply customer review filter
     */
    public void applyReviewFilter(String starRating) {
        logger.info("Applying review filter: " + starRating);
        try {
            WebElement reviewFilterLink = driver.findElement(
                By.xpath("//section[@aria-label='Customer Review']//a[contains(@aria-label, '" + starRating + "')]")
            );
            TestUtils.scrollToElement(driver, reviewFilterLink);
            reviewFilterLink.click();
        } catch (Exception e) {
            logger.error("Could not apply review filter", e);
        }
    }
    
    /**
     * Get results count from header
     */
    public String getResultsCountText() {
        try {
            WebElement resultsCount = driver.findElement(
                By.xpath("//div[@class='a-section a-spacing-small a-spacing-top-small']//span[1]")
            );
            return resultsCount.getText();
        } catch (Exception e) {
            return "";
        }
    }
}
