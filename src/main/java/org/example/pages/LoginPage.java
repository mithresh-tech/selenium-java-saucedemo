package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {

    // 1. The browser this page object will control
    private WebDriver driver;

    // 2. Locators — how Selenium finds each element on the page
    private By usernameField = By.id("user-name");
    private By passwordField = By.id("password");
    private By loginButton = By.id("login-button");
    private By errorMessage = By.cssSelector("[data-test='error']");

    // 3. Constructor — runs when you create a new LoginPage(driver)
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // 4. Actions — the actual behavior this page can perform
    public void enterUsername(String username) {
        driver.findElement(usernameField).sendKeys(username);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }

    // 5. A convenience method that combines the steps above
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    // 6. A check the test can use — is there an error visible?
    public String getErrorMessage() {
        WebElement error = driver.findElement(errorMessage);
        return error.getText();
    }
}