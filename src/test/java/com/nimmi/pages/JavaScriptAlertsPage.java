package com.nimmi.pages;

import java.time.Duration;
import java.util.Map;
import java.util.Objects;

import org.jspecify.annotations.NonNull;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.nimmi.utils.YamlReader;

public class JavaScriptAlertsPage {

    private final @NonNull WebDriver driver;
    private final @NonNull WebDriverWait wait;

    private final @NonNull By pageHeading;
    private final @NonNull By alertButton;
    private final @NonNull By confirmButton;
    private final @NonNull By promptButton;
    private final @NonNull By result;

    public JavaScriptAlertsPage(@NonNull WebDriver driver) {

        this.driver = driver;

        // Read selectors from shared Heroku selectors YAML
        Map<String, Object> root =
                YamlReader.read("/testdata/heroku-selectors.yaml");

        Map<String, Object> selectors =
                YamlReader.getMap(root, "javascriptAlerts");

        this.pageHeading = By.cssSelector(
                YamlReader.getString(selectors, "pageHeading"));

        this.alertButton = By.cssSelector(
                YamlReader.getString(selectors, "alertButton"));

        this.confirmButton = By.cssSelector(
                YamlReader.getString(selectors, "confirmButton"));

        this.promptButton = By.cssSelector(
                YamlReader.getString(selectors, "promptButton"));

        this.result = By.cssSelector(
                YamlReader.getString(selectors, "result"));

        // Read explicit wait from shared configuration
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

    public boolean isPageDisplayed(@NonNull String expectedHeading) {

        WebElement heading = Objects.requireNonNull(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        pageHeading)));

        String currentUrl =
                Objects.requireNonNull(driver.getCurrentUrl());

        return currentUrl.endsWith("/javascript_alerts")
                && Objects.requireNonNull(heading.getText())
                        .trim().equals(expectedHeading);
    }

    // JS Alert -Opens a JavaScript alert
    public void clickJsAlertButton() {

        wait.until(ExpectedConditions.elementToBeClickable(
                alertButton)).click();
    }

    // JS Confirm- Opens a confirmation dialog
    public void clickJsConfirmButton() {

        wait.until(ExpectedConditions.elementToBeClickable(
                confirmButton)).click();
    }

    // JS Prompt- Opens a prompt dialog
    public void clickJsPromptButton() {

        wait.until(ExpectedConditions.elementToBeClickable(
                promptButton)).click();
    }

    // Common alert handling- Waits until the browser dialog appears
    private @NonNull Alert waitForAlert() {

        return Objects.requireNonNull(
                wait.until(ExpectedConditions.alertIsPresent())
        );
    }

    //	Retrieves the popup message
    public @NonNull String getAlertText() {

        return Objects.requireNonNull(
                waitForAlert().getText()
        ).trim();
    }

    //Clicks OK
    public void acceptAlert() {

        waitForAlert().accept();
    }

    //Clicks Cancel
    public void dismissAlert() {

        waitForAlert().dismiss();
    }

    //Enters prompt text and accepts
    public void enterTextAndAccept(
            @NonNull String inputText) {

        Alert alert = waitForAlert();

        alert.sendKeys(inputText);
        alert.accept();
    }

    // Result verification -Retrieves the result from the webpage
    public @NonNull String getResultText() {

        WebElement resultElement = Objects.requireNonNull(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        result)));

        return Objects.requireNonNull(
                resultElement.getText()
        ).trim();
    }
}