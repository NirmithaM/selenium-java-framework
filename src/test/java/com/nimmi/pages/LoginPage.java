package com.nimmi.pages;

import java.time.Duration;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.Objects;
import org.jspecify.annotations.NonNull;

import com.nimmi.utils.YamlReader;

public class LoginPage {

    private final @NonNull WebDriver driver;
    private final @NonNull WebDriverWait wait;

    // Login page locators
    private final @NonNull By usernameField = By.id("user-name");
    private final @NonNull By passwordField = By.id("password");
    private final @NonNull By loginButton = By.id("login-button");
    private final @NonNull By errorMessage = By.cssSelector("[data-test='error']");

    // Products page locator
    private final @NonNull By inventoryContainer = By.id("inventory_container");

    public LoginPage(@NonNull WebDriver driver) {
        this.driver = driver;

        Map<String, Object> config =
                YamlReader.read("/config/config.yaml");

        Map<String, Object> timeouts =
                YamlReader.getMap(config, "timeouts");

        int waitSeconds =
                YamlReader.getInt(timeouts, "explicitWaitSeconds");

        this.wait = new WebDriverWait(
                driver,
                Objects.requireNonNull(Duration.ofSeconds(waitSeconds))
        );
     }
    //Checks login page visibility
    public boolean isLoginPageDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(usernameField)
        ).isDisplayed()
                && driver.findElement(passwordField).isDisplayed()
                && driver.findElement(loginButton).isDisplayed();
    }

    //Enters credentials and clicks login
    public void login(String username, String password) {

        WebElement usernameInput =
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        usernameField));

        usernameInput.clear();
        usernameInput.sendKeys(username);

        driver.findElement(passwordField).clear();
        driver.findElement(passwordField).sendKeys(password);

        wait.until(ExpectedConditions.elementToBeClickable(loginButton))
                .click();
    }
    
    //Checks successful navigation
    public boolean isProductsPageDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        inventoryContainer)
        ).isDisplayed();
    }
   
    //Retrieves login error message
    public String getErrorMessage() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(errorMessage)
        ).getText().trim();
    }
}