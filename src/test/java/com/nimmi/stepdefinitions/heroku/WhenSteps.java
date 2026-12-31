package com.nimmi.stepdefinitions.heroku;

import io.cucumber.java.en.When;
import java.util.Map;

import org.jspecify.annotations.NonNull;

import com.nimmi.driver.DriverFactory;
import com.nimmi.pages.DropdownPage;
import com.nimmi.pages.CheckboxesPage;
import com.nimmi.pages.DynamicControlsPage;
import com.nimmi.pages.DynamicLoadingPage;
import com.nimmi.pages.JavaScriptAlertsPage;
import com.nimmi.pages.MultipleWindowsPage;

import com.nimmi.utils.YamlReader;


public class WhenSteps {

    @When("I select {string} from the dropdown by visible text")
    public void selectByVisibleText(@NonNull String visibleText) {

        new DropdownPage(DriverFactory.getDriver())
                .selectByVisibleText(visibleText);
    }

    @When("I select an option with value {string} from the dropdown")
    public void selectByValue(@NonNull String value) {

        new DropdownPage(DriverFactory.getDriver())
                .selectByValue(value);
    }

    @When("I select the dropdown option at index {int}")
    public void selectByIndex(int index) {

        new DropdownPage(DriverFactory.getDriver())
                .selectByIndex(index);
    }

    
    //checkbox
    @When("I check checkbox {int}")
    public void checkCheckbox(int checkboxNumber) {

        new CheckboxesPage(DriverFactory.getDriver())
            .setCheckboxState(checkboxNumber, true);
    }

    @When("I uncheck checkbox {int}")
    public void uncheckCheckbox(int checkboxNumber) {

        new CheckboxesPage(DriverFactory.getDriver())
            .setCheckboxState(checkboxNumber, false);
    }


    //DynamicContriols
    @When("I remove the checkbox")
    public void removeCheckbox() {

        new DynamicControlsPage(DriverFactory.getDriver())
            .removeCheckbox();
    }

   @When("I add the checkbox")
   public void addCheckbox() {

        new DynamicControlsPage(DriverFactory.getDriver())
            .addCheckbox();
    }

    @When("I enable the text input")
    public void enableTextInput() {

        new DynamicControlsPage(DriverFactory.getDriver())
            .enableTextInput();
    }

    @When("I disable the text input")
    public void disableTextInput() {

        new DynamicControlsPage(DriverFactory.getDriver())
            .disableTextInput();
    }

    //Dynamic loading
    @When("I click the Start button")
    public void clickStartButton() {

        new DynamicLoadingPage(DriverFactory.getDriver())
            .clickStartButton();
    }


    //js allert
    private JavaScriptAlertsPage getJavaScriptAlertsPage() {
        return new JavaScriptAlertsPage(DriverFactory.getDriver());
    }

    @When("I click the JS Alert button")
    public void clickJsAlertButton() {

        getJavaScriptAlertsPage().clickJsAlertButton();
    }

    @When("I click the JS Confirm button")
    public void clickJsConfirmButton() {

        getJavaScriptAlertsPage().clickJsConfirmButton();
    }

    @When("I click the JS Prompt button")
    public void clickJsPromptButton() {
 
        getJavaScriptAlertsPage().clickJsPromptButton();
    }

    @When("I accept the browser alert")
    public void acceptBrowserAlert() {

        getJavaScriptAlertsPage().acceptAlert();
    }

    @When("I dismiss the browser alert")
    public void dismissBrowserAlert() {

        getJavaScriptAlertsPage().dismissAlert();
    }

    @When("I enter the configured text in the prompt and accept it")
    public void enterConfiguredTextInPrompt() {

        Map<String, Object> root =
            YamlReader.read("/testdata/heroku-data.yaml");

        Map<String, Object> alerts =
            YamlReader.getMap(root, "javascriptAlerts");

        Map<String, Object> prompt =
            YamlReader.getMap(alerts, "prompt");

        String inputText =
            YamlReader.getString(prompt, "inputText");

        getJavaScriptAlertsPage().enterTextAndAccept(inputText);
    }




    //Multiple Windows
    private MultipleWindowsPage getMultipleWindowsPage() {

        return new MultipleWindowsPage(DriverFactory.getDriver());
    }

    @When("I open the link in a new browser window")
    public void openLinkInNewBrowserWindow() {

        getMultipleWindowsPage().openNewWindowAndSwitchToIt();
    }

    @When("I switch back to the parent window")
    public void switchBackToParentWindow() {

        getMultipleWindowsPage().switchToParentWindow();
    }

    @When("I close the new window and return to the parent")
    public void closeNewWindowAndReturnToParent() {

        getMultipleWindowsPage().closeNewWindowAndReturnToParent();
    }


}