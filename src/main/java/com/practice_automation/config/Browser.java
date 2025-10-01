package com.practice_automation.config;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Browser {

    public static WebDriver createDriver() {
        System.setProperty("webdriver.chrome.driver", ConfProperties.getProperties("chrome.driver"));
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        return driver;
    }

}
