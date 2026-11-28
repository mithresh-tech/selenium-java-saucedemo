package org.example.tests;

import org.example.pages.LoginPage;
import org.example.pages.ProductsPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.example.utils.DriverFactory;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

public class ProductsTest {

    private WebDriver driver;
    private ProductsPage productsPage;

    @BeforeMethod
    public void setUp() {
        driver = DriverFactory.createDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com");

        // Log in first, since products page requires authentication
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        productsPage = new ProductsPage(driver);
    }

    @Test
    public void sortByPriceLowToHigh_shouldOrderCorrectly() {
        productsPage.sortBy("Price (low to high)");
        List<Double> prices = productsPage.getAllProductPrices();

        // Judge: check the list is actually sorted ascending
        List<Double> sortedCopy = prices.stream().sorted().toList();
        Assert.assertEquals(prices, sortedCopy, "Products were not sorted by price ascending");
    }

    @Test
    public void addingProductToCart_shouldUpdateBadgeCount() {
        productsPage.addProductsToCart(3);
        String badgeCount = productsPage.getCartBadgeCount();

        Assert.assertEquals(badgeCount, "3", "Cart badge did not reflect 3 added items");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
