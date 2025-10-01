package com.practice_automation.page;

import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;


public class BasePage {
    protected WebDriver driver;

    public BasePage (WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void open(String url) {
        driver.get(url);
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public void tab (WebElement element) {
        element.sendKeys(Keys.TAB);
    }

    public BasePage setText(WebElement element, String text) {
        element.clear();
        element.sendKeys(text);
        tab(element);
        return this;
    }

    public String getText(WebElement element) {
        return element.getAttribute("value");
    }

}
