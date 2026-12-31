package com.nimmi.runner;

import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.PLUGIN_PROPERTY_NAME;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.Suite;

@Suite                        //Defines a test suite
@IncludeEngines("cucumber")   //Selects the Cucumber engine
@SelectPackages("features")   //Discovers feature resources

@ConfigurationParameter(      //Configures glue and reporting
        key = GLUE_PROPERTY_NAME,
        value = "com.nimmi"
)

@ConfigurationParameter(
        key = PLUGIN_PROPERTY_NAME,
        value = "pretty,html:target/cucumber-report.html,json:target/cucumber-report.json"
)

public class TestRunner {
}