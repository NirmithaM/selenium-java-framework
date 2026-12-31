package com.nimmi.hooks;

import java.util.Map;

import com.nimmi.driver.DriverFactory;
import com.nimmi.utils.YamlReader;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {

    @Before("@saucedemo")
    public void setUpSauceDemo() {
        launchApplication("saucedemo");
    }

    @Before("@heroku")
    public void setUpHeroku() {
        DriverFactory.initializeDriver();
    }

    //avoids duplicating browser setup.
    private void launchApplication(String applicationName) {

        DriverFactory.initializeDriver();

        try {
            Map<String, Object> config =
                    YamlReader.read("/config/config.yaml");

            Map<String, Object> applications =
                    YamlReader.getMap(config, "application");

            Map<String, Object> application =
                    YamlReader.getMap(applications, applicationName);

            String baseUrl =
                    YamlReader.getString(application, "baseUrl");

            DriverFactory.getDriver().get(baseUrl);

        } catch (RuntimeException e) {
            DriverFactory.quitDriver();
            throw e;
        }
    }

    @After
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}