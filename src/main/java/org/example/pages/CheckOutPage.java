package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class CheckOutPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Step 1 fields (info form)
    private By firstNameField = By.id("first-name");
    private By lastNameField = By.id("last-name");
    private By postalCodeField = By.id("postal-code");
    private By continueButton = By.id("continue");
    private By errorMessage = By.cssSelector("[data-test='error']");

    // Step 2 (overview) elements
    private By itemTotal = By.className("summary_subtotal_label");
    private By taxLabel = By.className("summary_tax_label");
    private By totalLabel = By.className("summary_total_label");
    private By finishButton = By.id("finish");

    // Step 3 (confirmation)
    private By completeHeader = By.className("complete-header");

    public CheckOutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Step 1: fill in shipping info
    public void fillInfo(String firstName, String lastName, String postalCode) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameField)).sendKeys(firstName);
        driver.findElement(lastNameField).sendKeys(lastName);
        driver.findElement(postalCodeField).sendKeys(postalCode);
    }

    public void clickContinue() {
        wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();
    }

    public String getErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage)).getText();
    }

    // Step 2: verify order math
    public double getItemTotal() {
        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(itemTotal)).getText();
        return Double.parseDouble(text.replace("Item total: $", ""));
    }

    public double getTax() {
        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(taxLabel)).getText();
        return Double.parseDouble(text.replace("Tax: $", ""));
    }


    public double getTotal() {
        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(totalLabel)).getText();
        return Double.parseDouble(text.replace("Total: $", ""));
    }

    public void clickFinish() {
        driver.findElement(finishButton).click();
    }

    // Step 3: confirm order placed
    public String getCompleteMessage() {
        return driver.findElement(completeHeader).getText();
    }
}