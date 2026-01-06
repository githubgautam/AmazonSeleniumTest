package com.amazon.automation.pages;

import com.amazon.automation.utils.TestUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

/**
 * Page Object for Amazon Homepage
 */
public class HomePage extends BasePage {
    
    // Locators using @FindBy annotation
    @FindBy(id = "twotabsearchtextbox")
    private WebElement searchBox;
    
    @FindBy(id = "nav-search-submit-button")
    private WebElement searchButton;
    
    @FindBy(id = "searchDropdownBox")
    private WebElement categoryDropdown;
    
    @FindBy(id = "nav-logo-sprites")
    private WebElement amazonLogo;
    
    @FindBy(id = "nav-cart")
    private WebElement cartIcon;
    
    @FindBy(id = "nav-link-accountList")
    private WebElement accountAndLists;
    
    @FindBy(xpath = "//a[@data-csa-c-content-id='nav_cs_bestsellers']")
    private WebElement bestSellersLink;
    
    @FindBy(xpath = "//a[@data-csa-c-content-id='nav_cs_gb']")
    private WebElement todaysDealsLink;
    
    @FindBy(xpath = "//a[@data-csa-c-content-id='nav_cs_Registry']")
    private WebElement registryLink;
    
    // Dynamic locators
    private final By navigationLinks = By.cssSelector("#nav-xshop a");
    
    public HomePage(WebDriver driver) {
        super(driver);
    }
    
    /**
     * Enter search text in search box
     */
    public HomePage enterSearchText(String searchText) {
        logger.info("Entering search text: " + searchText);
        searchBox.clear();
        searchBox.sendKeys(searchText);
        return this;
    }
    
    /**
     * Click search button
     */
    public SearchResultsPage clickSearchButton() {
        logger.info("Clicking search button");
        searchButton.click();
        return new SearchResultsPage(driver);
    }
    
    /**
     * Perform search operation
     */
    public SearchResultsPage searchFor(String searchText) {
        enterSearchText(searchText);
        return clickSearchButton();
    }
    
    /**
     * Select category from dropdown
     */
    public HomePage selectCategory(String category) {
        logger.info("Selecting category: " + category);
        Select select = new Select(categoryDropdown);
        select.selectByVisibleText(category);
        return this;
    }
    
    /**
     * Search with category
     */
    public SearchResultsPage searchWithCategory(String searchText, String category) {
        selectCategory(category);
        enterSearchText(searchText);
        return clickSearchButton();
    }
    
    /**
     * Check if Amazon logo is displayed
     */
    public boolean isLogoDisplayed() {
        return amazonLogo.isDisplayed();
    }
    
    /**
     * Click on cart icon
     */
    public void clickCartIcon() {
        logger.info("Clicking cart icon");
        cartIcon.click();
    }
    
    /**
     * Click on Best Sellers link
     */
    public void clickBestSellers() {
        logger.info("Clicking Best Sellers link");
        bestSellersLink.click();
    }
    
    /**
     * Click on Today's Deals link
     */
    public void clickTodaysDeals() {
        logger.info("Clicking Today's Deals link");
        todaysDealsLink.click();
    }
    
    /**
     * Get all navigation link texts
     */
    public List<WebElement> getNavigationLinks() {
        return driver.findElements(navigationLinks);
    }
    
    /**
     * Verify homepage is loaded
     */
    public boolean isHomePageLoaded() {
        return isLogoDisplayed() && searchBox.isDisplayed();
    }
    
    /**
     * Get cart count
     */
    public String getCartCount() {
        try {
            WebElement cartCount = driver.findElement(By.id("nav-cart-count"));
            return cartCount.getText();
        } catch (Exception e) {
            return "0";
        }
    }
}
