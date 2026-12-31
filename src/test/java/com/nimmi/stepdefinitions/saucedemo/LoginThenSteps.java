package com.nimmi.stepdefinitions.saucedemo;

import org.junit.jupiter.api.Assertions;

import com.nimmi.driver.DriverFactory;
import com.nimmi.pages.LoginPage;
import com.nimmi.utils.LoginDataReader;

import io.cucumber.java.en.Then;

public class LoginThenSteps {

    @Then("user should navigate to the products page")
    public void verifyProductsPage() {

        LoginPage loginPage =
                new LoginPage(DriverFactory.getDriver());

        Assertions.assertTrue(
                loginPage.isProductsPageDisplayed(),
                "Products page was not displayed after login."
        );
    }

    @Then("an appropriate login error should be displayed")
    public void verifyInvalidLoginError() {

        LoginPage loginPage =
                new LoginPage(DriverFactory.getDriver());

        String actualMessage = loginPage.getErrorMessage();

        String expectedMessage =
                LoginDataReader.getValue("invalid", "expectedError");

        Assertions.assertEquals(
                actualMessage,
                expectedMessage,
                "Invalid login error message does not match."
        );
    }

    @Then("a locked user error should be displayed")
    public void verifyLockedUserError() {

        LoginPage loginPage =
                new LoginPage(DriverFactory.getDriver());

        String actualMessage = loginPage.getErrorMessage();

        String expectedMessage =
                LoginDataReader.getValue("locked", "expectedError");

        Assertions.assertEquals(
                actualMessage,
                expectedMessage,
                "Locked user error message does not match."
        );
    }
}