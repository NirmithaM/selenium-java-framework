package com.nimmi.driver;

import java.util.Locale;
import java.util.Map;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import org.jspecify.annotations.NonNull;

import com.nimmi.utils.YamlReader;

//This class is responsible for creating, accessing and closing browser instances.

public final class DriverFactory {

    private static final ThreadLocal<WebDriver> DRIVER =
            new ThreadLocal<>();
    //ThreadLocal gives each executing thread its own WebDriver reference

    private DriverFactory() {
        // Prevent object creation
    }

    public static void initializeDriver() {    //Creates the browser

        if (DRIVER.get() != null) {
            throw new IllegalStateException(
                    "WebDriver is already initialized for this thread.");
        }

        Map<String, Object> config =
                YamlReader.read("/config/config.yaml");

        Map<String, Object> browserConfig =
                YamlReader.getMap(config, "browser");

        String browserName = YamlReader
                .getString(browserConfig, "name")
                .toLowerCase(Locale.ROOT);

        boolean headless =
                YamlReader.getBoolean(browserConfig, "headless");

        WebDriver webDriver = createBrowser(browserName, headless);

        try {
            if (headless) {
                webDriver.manage().window()
                        .setSize(new Dimension(1920, 1080));
            } else {
                webDriver.manage().window().maximize();
            }

            DRIVER.set(webDriver);

        } catch (RuntimeException e) {
            webDriver.quit();
            throw e;
        }
    }

    private static WebDriver createBrowser(    //Selects the browser based on YAML
            String browserName, boolean headless) {

        return switch (browserName) {

            case "chrome" -> {
                ChromeOptions options = new ChromeOptions();

                if (headless) {
                    options.addArguments("--headless=new");
                    options.addArguments("--window-size=1920,1080");
                }

                yield new ChromeDriver(options);
            }

            case "firefox" -> {
                FirefoxOptions options = new FirefoxOptions();

                if (headless) {
                    options.addArguments("-headless");
                }

                yield new FirefoxDriver(options);
            }

            case "edge" -> {
                EdgeOptions options = new EdgeOptions();

                if (headless) {
                    options.addArguments("--headless=new");
                    options.addArguments("--window-size=1920,1080");
                }

                yield new EdgeDriver(options);
            }

            default -> throw new IllegalArgumentException(
                    "Unsupported browser: " + browserName
                    + ". Supported browsers: chrome, firefox, edge.");
        };
    }

    public static @NonNull WebDriver getDriver() {  //Returns the current WebDriver

        WebDriver webDriver = DRIVER.get();

        if (webDriver == null) {
            throw new IllegalStateException(
                    "WebDriver is not initialized. "
                    + "Call initializeDriver() first.");
        }

        return webDriver;
    }

    public static void quitDriver() {   //Closes the browser and cleans up

        WebDriver webDriver = DRIVER.get();

        if (webDriver != null) {
            try {
                webDriver.quit();
            } finally {
                DRIVER.remove();
            }
        }
    }
}