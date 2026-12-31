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

public class CheckboxesPage {

    private final @NonNull WebDriver driver;
    private final @NonNull WebDriverWait wait;

    private final @NonNull By pageHeading;
    private final @NonNull By checkboxInputs;

    public CheckboxesPage(@NonNull WebDriver driver) {

        this.driver = driver;

        // Read selectors from shared Heroku selectors YAML
        Map<String, Object> selectorRoot =
                YamlReader.read("/testdata/heroku-selectors.yaml");

        Map<String, Object> selectors =
                YamlReader.getMap(selectorRoot, "checkboxes");

        this.pageHeading = By.cssSelector(
                YamlReader.getString(selectors, "pageHeading"));

        this.checkboxInputs = By.cssSelector(
                YamlReader.getString(selectors, "checkboxInputs"));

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

    //Validates the page URL and heading
    public boolean isCheckboxesPageDisplayed(
            @NonNull String expectedHeading) {

        WebElement heading = Objects.requireNonNull(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        pageHeading)));

        List<WebElement> checkboxes = getCheckboxes();

        String currentUrl =
                Objects.requireNonNull(driver.getCurrentUrl());

        String actualHeading =
                Objects.requireNonNull(heading.getText()).trim();

        return currentUrl.endsWith("/checkboxes")
                && actualHeading.equals(expectedHeading)
                && !checkboxes.isEmpty();
    }

    //Retrieves both checkbox elements
    private @NonNull List<WebElement> getCheckboxes() {

        return Objects.requireNonNull(
                wait.until(ExpectedConditions
                        .visibilityOfAllElementsLocatedBy(checkboxInputs))
        );
    }

    //Retrieves a checkbox by its number
    private @NonNull WebElement getCheckbox(int checkboxNumber) {

        if (checkboxNumber < 1) {
            throw new IllegalArgumentException(
                    "Checkbox number must be greater than zero.");
        }

        List<WebElement> checkboxes = getCheckboxes();

        if (checkboxNumber > checkboxes.size()) {
            throw new IllegalArgumentException(
                    "Checkbox " + checkboxNumber
                            + " does not exist. Available checkboxes: "
                            + checkboxes.size());
        }

        return Objects.requireNonNull(
                checkboxes.get(checkboxNumber - 1));
    }

    //Returns the number of checkboxes
    public int getCheckboxCount() {
        return getCheckboxes().size();
    }

    //Checks whether a checkbox is selected
    public boolean isCheckboxSelected(int checkboxNumber) {
        return getCheckbox(checkboxNumber).isSelected();
    }

    //Checks visibility and enabled state
    public boolean areAllCheckboxesDisplayedAndEnabled() {

        for (WebElement checkbox : getCheckboxes()) {

            if (!checkbox.isDisplayed() || !checkbox.isEnabled()) {
                return false;
            }
        }

        return true;
    }

    //Checks or unchecks a checkbox
    public void setCheckboxState(
            int checkboxNumber, boolean shouldBeSelected) {

        WebElement checkbox = getCheckbox(checkboxNumber);

        // Click only when the checkbox is not already in the required state
        if (checkbox.isSelected() != shouldBeSelected) {

            Objects.requireNonNull(
                    wait.until(ExpectedConditions.elementToBeClickable(
                            checkbox))
            ).click();
        }
    }
}