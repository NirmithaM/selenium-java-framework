package com.nimmi.stepdefinitions.heroku;

import java.util.Map;

import org.junit.jupiter.api.Assertions;
import org.jspecify.annotations.NonNull;

import com.nimmi.utils.YamlReader;
import com.nimmi.driver.DriverFactory;
import com.nimmi.pages.DropdownPage;
import com.nimmi.pages.CheckboxesPage;
import com.nimmi.pages.DynamicControlsPage;
import com.nimmi.pages.DynamicLoadingPage;
import com.nimmi.pages.JavaScriptAlertsPage;
import com.nimmi.pages.MultipleWindowsPage;

import io.cucumber.java.en.Given;


public class GivenSteps {

    private @NonNull Map<String, Object> openHerokuPage(
            @NonNull String pageName) {

        Map<String, Object> config =
                YamlReader.read("/config/config.yaml");

        Map<String, Object> applications =
                YamlReader.getMap(config, "application");

        Map<String, Object> heroku =
                YamlReader.getMap(applications, "heroku");

        String baseUrl =
                YamlReader.getString(heroku, "baseUrl");

        Map<String, Object> root =
                YamlReader.read("/testdata/heroku-data.yaml");

        Map<String, Object> pageData =
                YamlReader.getMap(root, pageName);

        String pagePath =
                YamlReader.getString(pageData, "path");

        DriverFactory.getDriver().get(baseUrl + pagePath);

        return pageData;
    }

    //dropdown
    @Given("I am on the Heroku dropdown page")
    public void iAmOnHerokuDropdownPage() {

        Map<String, Object> dropdownData =
                openHerokuPage("dropdown");

        String expectedHeading =
                YamlReader.getString(dropdownData, "pageHeading");

        DropdownPage dropdownPage =
                new DropdownPage(DriverFactory.getDriver());

        Assertions.assertTrue(
                dropdownPage.isDropdownPageDisplayed(expectedHeading),
                "Heroku Dropdown page is not displayed."
        );
    }

    //checkbox
    @Given("I am on the Heroku checkboxes page")
    public void iAmOnHerokuCheckboxesPage() {

        Map<String, Object> checkboxesData =
                openHerokuPage("checkboxes");

        String expectedHeading =
                YamlReader.getString(checkboxesData, "pageHeading");

        CheckboxesPage checkboxesPage =
                new CheckboxesPage(DriverFactory.getDriver());

        Assertions.assertTrue(
                checkboxesPage.isCheckboxesPageDisplayed(expectedHeading),
                "Heroku Checkboxes page is not displayed."
        );
    }

    //DynamicControls
    @Given("I am on the Heroku dynamic controls page")
    public void iAmOnHerokuDynamicControlsPage() {

        Map<String, Object> pageData =
            openHerokuPage("dynamicControls");

        String expectedHeading =
            YamlReader.getString(pageData, "pageHeading");

        DynamicControlsPage dynamicControlsPage =
            new DynamicControlsPage(DriverFactory.getDriver());

        Assertions.assertTrue(
            dynamicControlsPage.isPageDisplayed(expectedHeading),
            "Heroku Dynamic Controls page is not displayed."
        );
    }

    //Dymanic loading
    @Given("I am on Heroku dynamic loading example {int}")
    public void iAmOnHerokuDynamicLoadingExample(int exampleNumber) {

        Map<String, Object> root =
            YamlReader.read("/testdata/heroku-data.yaml");

        Map<String, Object> dynamicData =
            YamlReader.getMap(root, "dynamicLoading");

        Map<String, Object> examples =
            YamlReader.getMap(dynamicData, "examples");

        Map<String, Object> exampleData =
            YamlReader.getMap(examples, String.valueOf(exampleNumber));

        // Read Heroku base URL
        Map<String, Object> config =
            YamlReader.read("/config/config.yaml");

        Map<String, Object> applications =
            YamlReader.getMap(config, "application");

        Map<String, Object> heroku =
            YamlReader.getMap(applications, "heroku");

        String baseUrl =
            YamlReader.getString(heroku, "baseUrl");

        String pathPrefix =
            YamlReader.getString(dynamicData, "pathPrefix");

        // Navigate to the selected example
        DriverFactory.getDriver().get(
            baseUrl + pathPrefix + exampleNumber);

        String pageHeading =
            YamlReader.getString(dynamicData, "pageHeading");

        String exampleHeading =
            YamlReader.getString(exampleData, "exampleHeading");

        DynamicLoadingPage page =
            new DynamicLoadingPage(DriverFactory.getDriver());

        Assertions.assertTrue(
            page.isPageDisplayed(
                    pageHeading, exampleHeading, exampleNumber),
            "Heroku Dynamic Loading example "
                    + exampleNumber + " is not displayed."
        );
    } 


    //js allert
    @Given("I am on the Heroku JavaScript alerts page")
    public void iAmOnHerokuJavaScriptAlertsPage() {

        Map<String, Object> pageData =
            openHerokuPage("javascriptAlerts");

        String expectedHeading =
            YamlReader.getString(pageData, "pageHeading");

        JavaScriptAlertsPage page =
            new JavaScriptAlertsPage(DriverFactory.getDriver());

        Assertions.assertTrue(
            page.isPageDisplayed(expectedHeading),
            "Heroku JavaScript Alerts page is not displayed."
        );
    }


    //multiple windows
    @Given("I am on the Heroku multiple windows page")
    public void iAmOnHerokuMultipleWindowsPage() {

        Map<String, Object> pageData =
            openHerokuPage("multipleWindows");

        String expectedHeading =
            YamlReader.getString(pageData, "pageHeading");

        MultipleWindowsPage page =
            new MultipleWindowsPage(DriverFactory.getDriver());

        Assertions.assertTrue(
            page.isParentPageDisplayed(expectedHeading),
            "Heroku Multiple Windows page is not displayed."
        );
    }


}