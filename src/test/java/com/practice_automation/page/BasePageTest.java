package com.practice_automation.page;

import com.practice_automation.config.Browser;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;

import java.time.Duration;

public class BasePageTest {
    protected WebDriver driver;
    protected WebDriverWait wait;

//    @BeforeSuite
    @BeforeClass
    public void setup() {
        driver = Browser.createDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

//    @AfterSuite
    @AfterClass
    public void teardown() {
        driver.quit();
    }
}
