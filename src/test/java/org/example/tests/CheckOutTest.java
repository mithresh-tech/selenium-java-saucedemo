package org.example.tests;

import org.example.pages.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.openqa.selenium.chrome.ChromeOptions;
import java.util.HashMap;
import java.util.Map;

public class CheckOutTest {

    private WebDriver driver;

    @BeforeMethod
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        options.setExperimentalOption("prefs", prefs);
        options.addArguments("--incognito");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addProductsToCart(2);
        productsPage.goToCart();
    }

    @Test
    public void completeCheckout_shouldShowOrderConfirmation() {
        CartPage cartPage = new CartPage(driver);
        cartPage.clickCheckout();

        CheckOutPage CheckOutPage = new CheckOutPage(driver);
        CheckOutPage.fillInfo("Mithreshwaran", "V", "625001");
        CheckOutPage.clickContinue();

        // Judge 1: verify the math is correct (item total + tax = total)
        double itemTotal = CheckOutPage.getItemTotal();
        double tax = CheckOutPage.getTax();
        double total = CheckOutPage.getTotal();
        Assert.assertEquals(total, itemTotal + tax, 0.01,
                "Total did not equal item total + tax");

        CheckOutPage.clickFinish();

        // Judge 2: verify order confirmation shown
        String confirmationMsg = CheckOutPage.getCompleteMessage();
        Assert.assertEquals(confirmationMsg, "Thank you for your order!");
    }

    @Test
    public void checkoutWithMissingInfo_shouldShowError() {
        CartPage cartPage = new CartPage(driver);
        cartPage.clickCheckout();

        CheckOutPage checkoutPage = new CheckOutPage(driver);
        checkoutPage.clickContinue(); // clicking continue with empty fields

        String error = checkoutPage.getErrorMessage();
        Assert.assertTrue(error.contains("First Name is required"),
                "Expected validation error for missing first name");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}