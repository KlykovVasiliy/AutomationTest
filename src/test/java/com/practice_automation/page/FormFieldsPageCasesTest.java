package com.practice_automation.page;

import com.practice_automation.config.ConfProperties;
import org.openqa.selenium.Alert;
import org.openqa.selenium.NoAlertPresentException;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FormFieldsPageCasesTest extends BasePageTest {
    private FormFieldsPage page;

    private final String password = "Password734";
    private final String milk = "Milk";
    private final String coffee = "Coffee";
    private final String color = "Yellow";
    private final String option = "Yes";
    private final String email = "Ivanov@gmail.com";


    @BeforeMethod
    public void pageOpen() {
        page = new FormFieldsPage(driver);
        page.open(ConfProperties.getProperties("page.form.fields"));
    }

    @Test(description = "Displaying alert message after clicking the Send button", priority = 1)
    public void testGetAlertSuccess() {
        String name = "Ivan";
        String textAlert = "Message received!";

        page.writeToFieldName(name)
                .writeToFieldPassword(password)
                .selectDrinks(milk)
                .selectDrinks(coffee)
                .selectColor(color)
                .selectDropdownMenu(option)
                .writeToFieldEmail(email)
                .writeToFieldMessage()
                .clickButtonSubmit();

        Alert alert = driver.switchTo().alert();
        Assert.assertEquals(alert.getText(), textAlert);
        alert.accept();
    }

    @Test(description = "Without alert", priority = 2)
    public void testGetAlertNegative() {
        page.writeToFieldName("")
                .writeToFieldPassword(password)
                .selectDrinks(milk)
                .selectDrinks(coffee)
                .selectColor(color)
                .selectDropdownMenu(option)
                .writeToFieldEmail(email)
                .writeToFieldMessage()
                .clickButtonSubmit();

        boolean noAlertException = false;
        try {
            Alert alert = driver.switchTo().alert();
            alert.accept();
        } catch (NoAlertPresentException e) {
            noAlertException = true;
        }

        Assert.assertTrue(noAlertException);
    }

}
