
package com.nimmi;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstSeleniumScript {

    public static void main(String[] args) {

        // Launch Chrome browser
        WebDriver driver = new ChromeDriver();

        // Open Google
        driver.get("https://www.google.com");

        // Get and print the page title
        String title = driver.getTitle();
        System.out.println("Page Title: " + title);

        // Close the browser
        //driver.quit();


        // Navigate to first website
        driver.navigate().to("https://www.saucedemo.com/");
        System.out.println("First Page: " + driver.getTitle());

        // Navigate to second website
        driver.navigate().to("https://the-internet.herokuapp.com/");
        System.out.println("Second Page: " + driver.getTitle());

        // Navigate backward
        driver.navigate().back();
        System.out.println("After Back: " + driver.getTitle());

        // Navigate forward
        driver.navigate().forward();
        System.out.println("After Forward: " + driver.getTitle());

        // Refresh the current page
        driver.navigate().refresh();
        System.out.println("After Refresh: " + driver.getTitle());

        //driver.quit();


        // Maximize browser
        driver.manage().window().maximize();

        // Open website
        driver.get("https://www.saucedemo.com/");

        // Get page title
        System.out.println("Page Title: " + driver.getTitle());

        // Get current URL
        System.out.println("Current URL: " + driver.getCurrentUrl());

        // Get page source
        System.out.println("Page Source: " + driver.getPageSource());

        // Minimize browser
        driver.manage().window().minimize();

       // Fullscreen browser
        driver.manage().window().fullscreen();
 
        driver.quit();
    }
    
}
