package com.nimmi.pages;

import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import org.jspecify.annotations.NonNull;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.nimmi.utils.YamlReader;

public class DynamicControlsPage {

    private final @NonNull WebDriver driver;
    private final @NonNull WebDriverWait wait;

    private final @NonNull By pageHeading;
    private final @NonNull By checkboxContainer;
    private final @NonNull By checkboxButton;
    private final @NonNull By checkboxMessage;
    private final @NonNull By textInput;
    private final @NonNull By inputButton;
    private final @NonNull By inputMessage;

    public DynamicControlsPage(@NonNull WebDriver driver) {

        this.driver = driver;

        // Read selectors from the shared Heroku selectors YAML
        Map<String, Object> root =
                YamlReader.read("/testdata/heroku-selectors.yaml");

        Map<String, Object> selectors =
                YamlReader.getMap(root, "dynamicControls");

        this.pageHeading = By.cssSelector(
                YamlReader.getString(selectors, "pageHeading"));

        this.checkboxContainer = By.cssSelector(
                YamlReader.getString(selectors, "checkboxContainer"));

        this.checkboxButton = By.cssSelector(
                YamlReader.getString(selectors, "checkboxButton"));

        this.checkboxMessage = By.cssSelector(
                YamlReader.getString(selectors, "checkboxMessage"));

        this.textInput = By.cssSelector(
                YamlReader.getString(selectors, "textInput"));

        this.inputButton = By.cssSelector(
                YamlReader.getString(selectors, "inputButton"));

        this.inputMessage = By.cssSelector(
                YamlReader.getString(selectors, "inputMessage"));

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

        String actualHeading =
                Objects.requireNonNull(heading.getText()).trim();

        return currentUrl.endsWith("/dynamic_controls")
                && actualHeading.equals(expectedHeading);
    }

    // Checkbox operations

    public boolean isCheckboxDisplayed() {

        List<WebElement> elements =
                driver.findElements(checkboxContainer);

        return !elements.isEmpty() && elements.get(0).isDisplayed();
    }

    public String getCheckboxButtonText() {

        return Objects.requireNonNull(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        checkboxButton)).getText()
        ).trim();
    }

    public String getCheckboxMessage() {

        return Objects.requireNonNull(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        checkboxMessage)).getText()
        ).trim();
    }

    public void removeCheckbox() {

        wait.until(ExpectedConditions.elementToBeClickable(
                checkboxButton)).click();

        // Wait until the checkbox is removed
        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                checkboxContainer));

        // Wait for the completion message and updated button
        wait.until(ExpectedConditions.textToBe(
                checkboxMessage, "It's gone!"));

        wait.until(ExpectedConditions.textToBe(
                checkboxButton, "Add"));
    }

    public void addCheckbox() {

        wait.until(ExpectedConditions.elementToBeClickable(
                checkboxButton)).click();

        // Wait until the checkbox returns
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                checkboxContainer));

        wait.until(ExpectedConditions.textToBe(
                checkboxMessage, "It's back!"));

        wait.until(ExpectedConditions.textToBe(
                checkboxButton, "Remove"));
    }

    // Text input operations

    public boolean isTextInputEnabled() {

        WebElement input = Objects.requireNonNull(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        textInput)));

        return input.isEnabled();  //Checks whether the text field can accept input.
    }

    public String getInputButtonText() {

        return Objects.requireNonNull(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        inputButton)).getText()
        ).trim();
    }

    public String getInputMessage() {

        return Objects.requireNonNull(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        inputMessage)).getText()
        ).trim();
    }

    public void enableTextInput() {

        wait.until(ExpectedConditions.elementToBeClickable(
                inputButton)).click();

        // Wait until the disabled input becomes enabled
        wait.until(ExpectedConditions.elementToBeClickable(
                textInput));

        wait.until(ExpectedConditions.textToBe(
                inputMessage, "It's enabled!"));

        wait.until(ExpectedConditions.textToBe(
                inputButton, "Disable"));
    }

    public void disableTextInput() {

        wait.until(ExpectedConditions.elementToBeClickable(
                inputButton)).click();

        // Wait until the input becomes disabled
        wait.until(driver -> !driver.findElement(textInput).isEnabled());

        wait.until(ExpectedConditions.textToBe(
                inputMessage, "It's disabled!"));

        wait.until(ExpectedConditions.textToBe(
                inputButton, "Enable"));
    }
}