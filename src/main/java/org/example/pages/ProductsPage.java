package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

import java.util.List;

public class ProductsPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By pageTitle = By.className("title");
    private By sortDropdown = By.className("product_sort_container");
    private By productNames = By.className("inventory_item_name");
    private By productPrices = By.className("inventory_item_price");
    private By addToCartButtons = By.cssSelector("button[id^='add-to-cart']");
    private By cartBadge = By.className("shopping_cart_badge");
    private By cartIcon = By.className("shopping_cart_link");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Check we're actually on the products page
    public boolean isPageDisplayed() {
        return driver.findElement(pageTitle).getText().equals("Products");
    }

    // Sort products — e.g. "Price (low to high)", "Name (A to Z)"
    public void sortBy(String visibleText) {
        Select dropdown = new Select(driver.findElement(sortDropdown));
        dropdown.selectByVisibleText(visibleText);
    }

    // Get all product names currently displayed, in order
    public List<String> getAllProductNames() {
        List<WebElement> elements = driver.findElements(productNames);
        return elements.stream().map(WebElement::getText).toList();
    }

    // Get all product prices as numbers (strips the "$")
    public List<Double> getAllProductPrices() {
        List<WebElement> elements = driver.findElements(productPrices);
        return elements.stream()
                .map(e -> Double.parseDouble(e.getText().replace("$", "")))
                .toList();
    }

    // Add the first product on the page to the cart
    public void addFirstProductToCart() {
        driver.findElements(addToCartButtons).get(0).click();
    }

    // Add a specific number of products to the cart (from the top of the list)
    public void addProductsToCart(int count) {
        List<WebElement> buttons = driver.findElements(addToCartButtons);
        for (int i = 0; i < count; i++) {
            buttons.get(i).click();
        }
    }

    // Read the number shown on the cart badge (e.g. "3")
    public String getCartBadgeCount() {
        return driver.findElement(cartBadge).getText();
    }

    // Click the cart icon to go to the cart page
    public void goToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartIcon)).click();
    }
}