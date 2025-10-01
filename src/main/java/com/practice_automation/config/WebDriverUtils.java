package com.practice_automation.config;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WebDriverUtils {

    public static void clickElement(WebDriver driver, WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            wait.until(ExpectedConditions.visibilityOf(element));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
            wait.until(ExpectedConditions.elementToBeClickable(element));

            try {
                element.click();
            } catch (ElementClickInterceptedException e) {
                Actions actions = new Actions(driver);
                actions.moveToElement(element).pause(Duration.ofMillis(500)).click().perform();
            }
        } catch (TimeoutException e) {
            throw new RuntimeException("Элемент не стал кликабельным в течение ожидания", e);
        }
    }
}
