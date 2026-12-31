package com.nimmi.stepdefinitions.heroku;

import java.util.List;
import java.util.Map;

import org.jspecify.annotations.NonNull;

import org.junit.jupiter.api.Assertions;

import com.nimmi.driver.DriverFactory;
import com.nimmi.utils.YamlReader;

import io.cucumber.java.en.Then;

import com.nimmi.pages.DropdownPage;
import com.nimmi.pages.CheckboxesPage;
import com.nimmi.pages.DynamicControlsPage;
import com.nimmi.pages.DynamicLoadingPage;
import com.nimmi.pages.JavaScriptAlertsPage;
import com.nimmi.pages.MultipleWindowsPage;


public class ThenSteps {

    private DropdownPage getDropdownPage() {
        return new DropdownPage(DriverFactory.getDriver());
    }

    private Map<String, Object> getDropdownData() {

        Map<String, Object> root =
                YamlReader.read("/testdata/heroku-data.yaml");

        return YamlReader.getMap(root, "dropdown");
    }

    //dropdown
    @Then("the default dropdown option should be selected")
    public void verifyDefaultOption() {

        String expectedOption =
                YamlReader.getString(
                        getDropdownData(), "defaultOption");

        Assertions.assertEquals(
                expectedOption,
                getDropdownPage().getSelectedOptionText()
        );
    }

    @Then("the dropdown should contain all configured options")
    public void verifyAvailableOptions() {

        List<String> expectedOptions =
                YamlReader.getStringList(
                        getDropdownData(), "expectedOptions");

        List<String> actualOptions =
                getDropdownPage().getAvailableOptionTexts();

        Assertions.assertEquals(
                expectedOptions,
                actualOptions
        );
    }

    @Then("the selected dropdown option should be {string}")
    public void verifySelectedOption(@NonNull String expectedOption) {

        Assertions.assertEquals(
                expectedOption,
                getDropdownPage().getSelectedOptionText()
        );
    }

    //checkbox
    private @NonNull CheckboxesPage getCheckboxesPage() {

        return new CheckboxesPage(DriverFactory.getDriver());
    }

    private @NonNull Map<String, Object> getCheckboxesData() {

        Map<String, Object> root =
            YamlReader.read("/testdata/heroku-data.yaml");

        return YamlReader.getMap(root, "checkboxes");
    }

    @Then("the default checkbox states should match configured test data")
    public void verifyDefaultCheckboxStates() {

        Map<String, Object> data = getCheckboxesData();

        int expectedCount =
            YamlReader.getInt(data, "expectedCheckboxCount");

        boolean firstExpected =
                YamlReader.getBoolean(
                    data, "firstCheckboxInitiallySelected");

        boolean secondExpected =
                YamlReader.getBoolean(
                    data, "secondCheckboxInitiallySelected");

        CheckboxesPage page = getCheckboxesPage();

        Assertions.assertEquals(
            expectedCount,
            page.getCheckboxCount(),
            "Checkbox count does not match."
        );

        Assertions.assertEquals(
            firstExpected,
            page.isCheckboxSelected(1),
            "Initial state of checkbox 1 does not match."
        );

        Assertions.assertEquals(
            secondExpected,
            page.isCheckboxSelected(2),
            "Initial state of checkbox 2 does not match."
        );
    }

    @Then("all checkboxes should be displayed and enabled")
    public void verifyCheckboxesDisplayedAndEnabled() {

        Assertions.assertTrue(
            getCheckboxesPage().areAllCheckboxesDisplayedAndEnabled(),
            "One or more checkboxes are not displayed or enabled."
        );
    } 

    @Then("checkbox {int} should be checked")
    public void verifyCheckboxIsChecked(int checkboxNumber) {

        Assertions.assertTrue(
            getCheckboxesPage().isCheckboxSelected(checkboxNumber),
            "Checkbox " + checkboxNumber + " is not checked."
        );
    }

    @Then("checkbox {int} should be unchecked")
    public void verifyCheckboxIsUnchecked(int checkboxNumber) {

        Assertions.assertFalse(
            getCheckboxesPage().isCheckboxSelected(checkboxNumber),
            "Checkbox " + checkboxNumber + " is not unchecked."
        );
    }



    //DymanicControls
    private DynamicControlsPage getDynamicControlsPage() {

        return new DynamicControlsPage(DriverFactory.getDriver());
    }

    private Map<String, Object> getDynamicControlsData() {

        Map<String, Object> root =
            YamlReader.read("/testdata/heroku-data.yaml");

        return YamlReader.getMap(root, "dynamicControls");
    }

    @Then("the initial dynamic controls should match configured test data")
    public void verifyInitialDynamicControls() {

        Map<String, Object> data = getDynamicControlsData();

        Map<String, Object> checkboxData =
            YamlReader.getMap(data, "checkbox");

        Map<String, Object> inputData =
            YamlReader.getMap(data, "input");

        DynamicControlsPage page = getDynamicControlsPage();

        Assertions.assertEquals(
            YamlReader.getBoolean(checkboxData, "initiallyDisplayed"),
            page.isCheckboxDisplayed(),
            "Initial checkbox visibility does not match."
        );

        Assertions.assertEquals(
            YamlReader.getString(checkboxData, "initialButtonText"),
            page.getCheckboxButtonText()
        );

        Assertions.assertEquals(
            YamlReader.getBoolean(inputData, "initiallyEnabled"),
            page.isTextInputEnabled(),
            "Initial input enabled state does not match."
        );

        Assertions.assertEquals(
            YamlReader.getString(inputData, "initialButtonText"),
            page.getInputButtonText()
        );
    }

    @Then("the checkbox should be removed with the configured message")
    public void verifyCheckboxRemoved() {

        Map<String, Object> data = getDynamicControlsData();

        Map<String, Object> checkboxData =
             YamlReader.getMap(data, "checkbox");

       DynamicControlsPage page = getDynamicControlsPage();

        Assertions.assertFalse(
            page.isCheckboxDisplayed(),
            "Checkbox is still displayed after removal."
        );

        Assertions.assertEquals(
            YamlReader.getString(checkboxData, "removedMessage"),
            page.getCheckboxMessage()
        );

        Assertions.assertEquals(
            YamlReader.getString(checkboxData, "removedButtonText"),
            page.getCheckboxButtonText()
        );
    }

    @Then("the checkbox should be restored with the configured message")
    public void verifyCheckboxRestored() {

        Map<String, Object> data = getDynamicControlsData();

        Map<String, Object> checkboxData =
            YamlReader.getMap(data, "checkbox");

        DynamicControlsPage page = getDynamicControlsPage();

        Assertions.assertTrue(
            page.isCheckboxDisplayed(),
            "Checkbox was not restored."
        );

        Assertions.assertEquals(
            YamlReader.getString(checkboxData, "restoredMessage"),
            page.getCheckboxMessage()
        );

        Assertions.assertEquals(
            YamlReader.getString(checkboxData, "restoredButtonText"),
            page.getCheckboxButtonText()
        );
    }

    @Then("the text input should be enabled with the configured message")
    public void verifyTextInputEnabled() {
 
        Map<String, Object> data = getDynamicControlsData();

        Map<String, Object> inputData =
            YamlReader.getMap(data, "input");

        DynamicControlsPage page = getDynamicControlsPage();

        Assertions.assertTrue(
            page.isTextInputEnabled(),
            "Text input is not enabled."
        );

        Assertions.assertEquals(
            YamlReader.getString(inputData, "enabledMessage"),
            page.getInputMessage()
        );

        Assertions.assertEquals(
            YamlReader.getString(inputData, "enabledButtonText"),
            page.getInputButtonText()
        );
    }

    @Then("the text input should be disabled with the configured message")
    public void verifyTextInputDisabled() {

        Map<String, Object> data = getDynamicControlsData();

        Map<String, Object> inputData =
            YamlReader.getMap(data, "input");

        DynamicControlsPage page = getDynamicControlsPage();

        Assertions.assertFalse(
            page.isTextInputEnabled(),
            "Text input is still enabled."
        );

        Assertions.assertEquals(
            YamlReader.getString(inputData, "disabledMessage"),
            page.getInputMessage()
        );

        Assertions.assertEquals(
            YamlReader.getString(inputData, "disabledButtonText"),
            page.getInputButtonText()
        );
    }
 
  


    //Dymanic loading
    @Then("the result element should initially match example {int}")
    public void verifyInitialResultState(int exampleNumber) {

        Map<String, Object> root =
            YamlReader.read("/testdata/heroku-data.yaml");

        Map<String, Object> dynamicData =
            YamlReader.getMap(root, "dynamicLoading");

        Map<String, Object> examples =
            YamlReader.getMap(dynamicData, "examples");

        Map<String, Object> exampleData =
            YamlReader.getMap(examples, String.valueOf(exampleNumber));

        String expectedState =
            YamlReader.getString(exampleData, "initialElementState");

        DynamicLoadingPage page =
            new DynamicLoadingPage(DriverFactory.getDriver());

        switch (expectedState) {

            case "hidden":
                Assertions.assertTrue(
                    page.isFinishElementPresent(),
                    "Expected result element is not present in the DOM."
                );

                Assertions.assertFalse(
                    page.isFinishElementVisible(),
                    "Expected result element to be hidden."
                );
                break;

            case "absent":
                Assertions.assertFalse(
                    page.isFinishElementPresent(),
                    "Result element should not exist before loading."
                );
                break;

            default:
                Assertions.fail(
                    "Unsupported initial element state: " + expectedState
                );
        }
    }

    @Then("the dynamically loaded result should display the expected message")
    public void verifyDynamicLoadingResult() {

        Map<String, Object> root =
           YamlReader.read("/testdata/heroku-data.yaml");

        Map<String, Object> dynamicData =
            YamlReader.getMap(root, "dynamicLoading");

        String expectedMessage =
            YamlReader.getString(dynamicData, "expectedMessage");

        String actualMessage =
                new DynamicLoadingPage(DriverFactory.getDriver())
                    .waitForFinishText();

        Assertions.assertEquals(
            expectedMessage,
            actualMessage,
            "Dynamically loaded message does not match."
        );
    }





    //js allerts
    private JavaScriptAlertsPage getJavaScriptAlertsPage() {

        return new JavaScriptAlertsPage(DriverFactory.getDriver());
    }

    private Map<String, Object> getJavaScriptAlertsData() {

        Map<String, Object> root =
            YamlReader.read("/testdata/heroku-data.yaml");

        return YamlReader.getMap(root, "javascriptAlerts");
    }

    @Then("the alert message should match configured section {string}")
    public void verifyAlertMessage(@NonNull String sectionName) {

        Map<String, Object> alerts = getJavaScriptAlertsData();

        Map<String, Object> alertSection =
            YamlReader.getMap(alerts, sectionName);

        String expectedMessage =
            YamlReader.getString(alertSection, "message");

        String actualMessage =
            getJavaScriptAlertsPage().getAlertText();

        Assertions.assertEquals(
            expectedMessage,
            actualMessage,
            "Browser alert message does not match."
        );
    }

    @Then("the page result should match configured result {string}")
    public void verifyPageResult(@NonNull String resultName) {

        Map<String, Object> alerts = getJavaScriptAlertsData();

        Map<String, Object> expectedResults =
            YamlReader.getMap(alerts, "expectedResults");

        String expectedResult =
            YamlReader.getString(expectedResults, resultName);

        String actualResult =
            getJavaScriptAlertsPage().getResultText();

        Assertions.assertEquals(
            expectedResult,
            actualResult,
            "JavaScript alert result does not match."
        );
    }




    //MultiplevWindowsvPage
    private MultipleWindowsPage getMultipleWindowsPage() {

        return new MultipleWindowsPage(DriverFactory.getDriver());
    }

    private Map<String, Object> getMultipleWindowsData() {

        Map<String, Object> root =
            YamlReader.read("/testdata/heroku-data.yaml");

        return YamlReader.getMap(root, "multipleWindows");
    }

    @Then("two browser windows should be open")
    public void verifyTwoBrowserWindows() {

        int expectedCount =
                YamlReader.getInt(
                    getMultipleWindowsData(), "expectedWindowCount");

        Assertions.assertEquals(
            expectedCount,
            getMultipleWindowsPage().getWindowCount(),
            "Expected two browser windows to be open."
        );
    }

    @Then("the new browser window should display the configured heading")
    public void verifyNewWindowHeading() {

        String expectedHeading =
            YamlReader.getString(
                    getMultipleWindowsData(), "newWindowHeading");

        Assertions.assertTrue(
            getMultipleWindowsPage().isNewWindowDisplayed(expectedHeading),
            "New browser window heading does not match."
        );
    }

    @Then("the parent window should display the configured heading")
    public void verifyParentWindowHeading() {

        String expectedHeading =
                YamlReader.getString(
                    getMultipleWindowsData(), "pageHeading");

        Assertions.assertTrue(
            getMultipleWindowsPage().isParentPageDisplayed(expectedHeading),
            "Parent browser window heading does not match."
        );
    }

    @Then("only the parent browser window should remain open")
    public void verifyOnlyParentWindowRemains() {

        int expectedCount =
                YamlReader.getInt(
                    getMultipleWindowsData(),
                    "expectedParentWindowCount");

        Assertions.assertEquals(
            expectedCount,
            getMultipleWindowsPage().getWindowCount(),
            "Unexpected number of browser windows remain open."
        );

        verifyParentWindowHeading();
    }

}