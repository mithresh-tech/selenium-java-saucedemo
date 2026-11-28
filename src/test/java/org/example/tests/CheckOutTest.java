package org.example.tests;

import org.example.pages.CartPage;
import org.example.pages.CheckOutPage;
import org.example.pages.LoginPage;
import org.example.pages.ProductsPage;
import org.example.utils.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CheckOutTest {

    private WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = DriverFactory.createDriver();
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

        CheckOutPage checkoutPage = new CheckOutPage(driver);
        checkoutPage.fillInfo("Mithreshwaran", "R", "625001");
        checkoutPage.clickContinue();

        double itemTotal = checkoutPage.getItemTotal();
        double tax = checkoutPage.getTax();
        double total = checkoutPage.getTotal();
        Assert.assertEquals(total, itemTotal + tax, 0.01,
                "Total did not equal item total + tax");

        checkoutPage.clickFinish();

        String confirmationMsg = checkoutPage.getCompleteMessage();
        Assert.assertEquals(confirmationMsg, "Thank you for your order!");
    }

    @Test
    public void checkoutWithMissingInfo_shouldShowError() {
        CartPage cartPage = new CartPage(driver);
        cartPage.clickCheckout();

        CheckOutPage checkoutPage = new CheckOutPage(driver);
        checkoutPage.clickContinue();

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