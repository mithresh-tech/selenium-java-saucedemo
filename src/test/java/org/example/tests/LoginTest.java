package org.example.tests;

import org.example.pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.example.utils.DriverFactory;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest {

    // 1. This will hold our browser session for each test
    private WebDriver driver;

    // 2. Runs BEFORE every test method — opens a fresh browser
    @BeforeMethod
    public void setUp() {
        driver =  DriverFactory.createDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com");
    }

    // 3. The actual test
    @Test
    public void validLogin_shouldGoToProductsPage() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        // Judge: check the URL changed to the inventory/products page
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("inventory"),
                "Expected to land on inventory page after valid login");
    }

    @Test
    public void invalidLogin_shouldShowErrorMessage() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("wrong_user", "wrong_pass");

        // Judge: check the error message text
        String actualError = loginPage.getErrorMessage();
        Assert.assertTrue(actualError.contains("Username and password do not match"),
                "Expected an error message for invalid credentials");
    }

    // 4. Runs AFTER every test method — closes the browser
    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}