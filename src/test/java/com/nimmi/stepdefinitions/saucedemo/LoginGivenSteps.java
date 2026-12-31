package com.nimmi.stepdefinitions.saucedemo;

import org.junit.jupiter.api.Assertions;

import com.nimmi.driver.DriverFactory;
import com.nimmi.pages.LoginPage;

import io.cucumber.java.en.Given;

public class LoginGivenSteps {

    @Given("user is on the SauceDemo login page")
    public void userIsOnLoginPage() {

        LoginPage loginPage =
                new LoginPage(DriverFactory.getDriver());

        Assertions.assertTrue(
                loginPage.isLoginPageDisplayed(),
                "SauceDemo login page is not displayed."
        );
    }
}