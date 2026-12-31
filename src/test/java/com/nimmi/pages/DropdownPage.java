//This is our Page Object class. It contains the locators and all dropdown interactions.
package com.nimmi.pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import org.jspecify.annotations.NonNull;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;  //Select is specifically intended for native HTML <select> elements.
import org.openqa.selenium.support.ui.WebDriverWait;

import com.nimmi.utils.YamlReader;

public class DropdownPage {

    private final @NonNull WebDriver driver;
    private final @NonNull WebDriverWait wait;

    private final @NonNull By pageHeading;
    private final @NonNull By dropdownElement;

    public DropdownPage(@NonNull WebDriver driver) {

        this.driver = driver;

        // Load page selectors from YAML
        Map<String, Object> selectorRoot =
                YamlReader.read("/testdata/heroku-selectors.yaml");

        Map<String, Object> selectors =
                YamlReader.getMap(selectorRoot, "dropdown");

        this.pageHeading = By.cssSelector(
                YamlReader.getString(selectors, "pageHeading"));

        this.dropdownElement = By.cssSelector(
                YamlReader.getString(selectors, "selectElement"));

        // Load explicit wait from configuration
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

    public boolean isDropdownPageDisplayed( @NonNull String expectedHeading) {

        WebElement heading = Objects.requireNonNull(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                    pageHeading)));

        WebElement dropdown = Objects.requireNonNull(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                    dropdownElement)));

        String currentUrl =
                Objects.requireNonNull(driver.getCurrentUrl());

        String actualHeading =
                Objects.requireNonNull(heading.getText()).trim();

        return currentUrl.endsWith("/dropdown")
                && actualHeading.equals(expectedHeading)
                && dropdown.isDisplayed();
    }

    private @NonNull Select getDropdown() {

        WebElement element = Objects.requireNonNull(
                wait.until(ExpectedConditions.elementToBeClickable(
                        dropdownElement)));

        return new Select(element);
    }

    public @NonNull String getSelectedOptionText() {

        return Objects.requireNonNull(
                getDropdown().getFirstSelectedOption().getText()
        ).trim();
    }

    public @NonNull List<@NonNull String> getAvailableOptionTexts() {

        List<@NonNull String> optionTexts = new ArrayList<>();

        for (WebElement option : getDropdown().getOptions()) {  //Gets all dropdown options

            optionTexts.add(
                    Objects.requireNonNull(option.getText()).trim());
        }

        return List.copyOf(optionTexts);
    }

    public void selectByVisibleText(String visibleText) {   //Selects using displayed text
        getDropdown().selectByVisibleText(visibleText);
    }

    public void selectByValue(String value) {   //Selects using the option's value
        getDropdown().selectByValue(value);
    }

    public void selectByIndex(int index) {   //Selects using the option's zero-based position
        getDropdown().selectByIndex(index);
    }
}