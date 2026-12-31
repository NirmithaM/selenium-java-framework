package com.nimmi.stepdefinitions.saucedemo;

import com.nimmi.driver.DriverFactory;
import com.nimmi.pages.LoginPage;
import com.nimmi.utils.LoginDataReader;

import io.cucumber.java.en.When;

public class LoginWhenSteps {

    @When("user logs in with valid credentials")
    public void loginWithValidCredentials() {

        LoginPage loginPage =
                new LoginPage(DriverFactory.getDriver());

        loginPage.login(
                LoginDataReader.getValue("valid", "username"),
                LoginDataReader.getValue("valid", "password")
        );
    }

    @When("user logs in with invalid credentials")
    public void loginWithInvalidCredentials() {

        LoginPage loginPage =
                new LoginPage(DriverFactory.getDriver());

        loginPage.login(
                LoginDataReader.getValue("invalid", "username"),
                LoginDataReader.getValue("invalid", "password")
        );
    }

    @When("user logs in with locked user credentials")
    public void loginWithLockedUserCredentials() {

        LoginPage loginPage =
                new LoginPage(DriverFactory.getDriver());

        loginPage.login(
                LoginDataReader.getValue("locked", "username"),
                LoginDataReader.getValue("locked", "password")
        );
    }
}