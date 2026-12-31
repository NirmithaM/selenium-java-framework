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

public class DynamicLoadingPage {

    private final @NonNull WebDriver driver;
    private final @NonNull WebDriverWait wait;

    private final @NonNull By pageHeading;
    private final @NonNull By exampleHeading;
    private final @NonNull By startButton;
    private final @NonNull By finishContainer;
    private final @NonNull By finishText;

    public DynamicLoadingPage(@NonNull WebDriver driver) {

        this.driver = driver;

        // Load selectors from shared Heroku YAML
        Map<String, Object> root =
                YamlReader.read("/testdata/heroku-selectors.yaml");

        Map<String, Object> selectors =
                YamlReader.getMap(root, "dynamicLoading");

        this.pageHeading = By.cssSelector(
                YamlReader.getString(selectors, "pageHeading"));

        this.exampleHeading = By.cssSelector(
                YamlReader.getString(selectors, "exampleHeading"));

        this.startButton = By.cssSelector(
                YamlReader.getString(selectors, "startButton"));

        this.finishContainer = By.cssSelector(
                YamlReader.getString(selectors, "finishContainer"));

        this.finishText = By.cssSelector(
                YamlReader.getString(selectors, "finishText"));

        // Load explicit wait from shared configuration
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

    //	Verifies the correct example page
    public boolean isPageDisplayed(
            @NonNull String expectedHeading,
            @NonNull String expectedExampleHeading,
            int exampleNumber) {

        WebElement heading = Objects.requireNonNull(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        pageHeading)));

        WebElement example = Objects.requireNonNull(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        exampleHeading)));

        WebElement start = Objects.requireNonNull(
                wait.until(ExpectedConditions.elementToBeClickable(
                        startButton)));

        String currentUrl =
                Objects.requireNonNull(driver.getCurrentUrl());

        return currentUrl.endsWith(
                    "/dynamic_loading/" + exampleNumber)
                && Objects.requireNonNull(heading.getText())
                        .trim().equals(expectedHeading)
                && Objects.requireNonNull(example.getText())
                        .trim().equals(expectedExampleHeading)
                && start.isDisplayed();
    }

    //Checks whether the result exists in the DOM
    public boolean isFinishElementPresent() {

        return !driver.findElements(finishContainer).isEmpty();
    }

    //	Checks whether the result is visible
    public boolean isFinishElementVisible() {

        List<WebElement> elements =
                driver.findElements(finishContainer);

        return !elements.isEmpty() && elements.get(0).isDisplayed();
    }

    //Starts the loading process
    public void clickStartButton() {

        wait.until(ExpectedConditions.elementToBeClickable(
                startButton)).click();
    }

    //Waits until the result becomes visible and retrieves its text
    public @NonNull String waitForFinishText() {

        WebElement result = Objects.requireNonNull(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        finishText)));

        return Objects.requireNonNull(result.getText()).trim();
    }
}