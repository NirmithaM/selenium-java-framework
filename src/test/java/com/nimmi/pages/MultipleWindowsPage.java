package com.nimmi.pages;

import java.time.Duration;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import org.jspecify.annotations.NonNull;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchWindowException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.nimmi.utils.YamlReader;

public class MultipleWindowsPage {

    private final @NonNull WebDriver driver;
    private final @NonNull WebDriverWait wait;

    private final @NonNull By pageHeading;
    private final @NonNull By openNewWindowLink;
    private final @NonNull By newWindowHeading;

    private final @NonNull String parentPath;
    private final @NonNull String newWindowPath;
    private final int expectedWindowCount;

    public MultipleWindowsPage(@NonNull WebDriver driver) {

        this.driver = driver;

        // Read selectors from shared YAML
        Map<String, Object> selectorRoot =
                YamlReader.read("/testdata/heroku-selectors.yaml");

        Map<String, Object> selectors =
                YamlReader.getMap(selectorRoot, "multipleWindows");

        this.pageHeading = By.cssSelector(
                YamlReader.getString(selectors, "pageHeading"));

        this.openNewWindowLink = By.cssSelector(
                YamlReader.getString(selectors, "openNewWindowLink"));

        this.newWindowHeading = By.cssSelector(
                YamlReader.getString(selectors, "newWindowHeading"));

        // Read page configuration from shared YAML
        Map<String, Object> dataRoot =
                YamlReader.read("/testdata/heroku-data.yaml");

        Map<String, Object> windowData =
                YamlReader.getMap(dataRoot, "multipleWindows");

        this.parentPath =
                YamlReader.getString(windowData, "path");

        this.newWindowPath =
                YamlReader.getString(windowData, "newWindowPath");

        this.expectedWindowCount =
                YamlReader.getInt(windowData, "expectedWindowCount");

        // Read common explicit wait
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

    public boolean isParentPageDisplayed(
            @NonNull String expectedHeading) {

        WebElement heading = Objects.requireNonNull(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        pageHeading)));

        return Objects.requireNonNull(driver.getCurrentUrl())
                    .endsWith(parentPath)
                && Objects.requireNonNull(heading.getText())
                    .trim().equals(expectedHeading);
    }

    public void openNewWindowAndSwitchToIt() {

        // Store the original window handle
        String parentHandle = driver.getWindowHandle();

        // Click the link that opens the child window
        wait.until(ExpectedConditions.elementToBeClickable(
                openNewWindowLink)).click();

        // Wait until the second window is available
        wait.until(ExpectedConditions.numberOfWindowsToBe(
                expectedWindowCount));

        // Identify the new window by comparing handles
        Set<String> handles = driver.getWindowHandles();

        String childHandle = handles.stream()
                .filter(handle -> !handle.equals(parentHandle))
                .findFirst()
                .orElseThrow(() -> new NoSuchWindowException(
                        "New browser window was not found."));

        // Switch Selenium focus to the new window
        driver.switchTo().window(childHandle);

        // Wait until the new page is loaded
        wait.until(ExpectedConditions.urlContains(newWindowPath));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                newWindowHeading));
    }

    public int getWindowCount() {
        return driver.getWindowHandles().size();
    }

    public boolean isNewWindowDisplayed(
            @NonNull String expectedHeading) {

        WebElement heading = Objects.requireNonNull(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        newWindowHeading)));

        return Objects.requireNonNull(driver.getCurrentUrl())
                    .endsWith(newWindowPath)
                && Objects.requireNonNull(heading.getText())
                    .trim().equals(expectedHeading);
    }

    public void switchToParentWindow() {

        Set<String> handles = driver.getWindowHandles();

        // Search for the original window using its configured URL path
        for (String handle : handles) {

            driver.switchTo().window(handle);

            if (Objects.requireNonNull(driver.getCurrentUrl())
                    .endsWith(parentPath)) {

                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        pageHeading));

                return;
            }
        }

        throw new NoSuchWindowException(
                "Original parent window could not be found.");
    }

    public void closeNewWindowAndReturnToParent() {

        if (!Objects.requireNonNull(driver.getCurrentUrl())
                .endsWith(newWindowPath)) {

            throw new IllegalStateException(
                    "Cannot close the window because the child window "
                            + "is not currently selected.");
        }

        // Close only the current child window
        driver.close();

        // Switch back to the remaining parent window
        switchToParentWindow();
    }
}