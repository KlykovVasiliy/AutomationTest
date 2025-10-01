package com.practice_automation.page;

import com.practice_automation.config.ConfProperties;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
Тесты долго выполняются, так как перед выполнением каждого теста объект FormFieldsPage создает новый экземпляр page.
Это сделано с целью чтобы результат предыдущего метода не влиял на выполнение последующих. Происходит тестирование
 нескольких вариантов выборки.
 */
public class FormFieldsPageMethodsTest extends BasePageTest {

    private FormFieldsPage page;

    @BeforeMethod
//    @BeforeClass
    public void pageOpen() {
        page = new FormFieldsPage(driver);
        page.open(ConfProperties.getProperties("page.form.fields"));
    }

    @Test(description = "Verify title page", priority = 1)
    public void testFormFieldsPage() {
        String pageTitle = page.getPageTitle();
        Assert.assertEquals(pageTitle, "Form Fields | Practice Automation"
                , "The page title doesn't match");
    }

    @Test(description = "Name input verification", priority = 2)
    public void testWriteToFieldName() {
        String name = "Ivan";
        page.writeToFieldName(name);
        String nameFromPage = page.getTextFieldName();
        Assert.assertEquals(nameFromPage, name, "The entered name does not match");
    }

    @Test(description = "Name input verification, empty value", priority = 3)
    public void testWriteToFieldNameEmptyString() {
        String name = "";
        page.writeToFieldName(name);
        String nameFromPage = page.getTextFieldName();
        Assert.assertEquals(nameFromPage, name, "The length of the string is greater than zero");
    }

    @Test(description = "Password input verification", priority = 4)
    public void testWriteToFieldPassword() {
        String password = "Password734";
        page.writeToFieldPassword(password);
        String passwordFromPage = page.getTextPassword();
        Assert.assertEquals(passwordFromPage, password);
    }

    @Test(description = "Checking the selection of one drink", priority = 5)
    public void testSelectDrinks() {
        String drink = "Milk";
        page.selectDrinks(drink);
        Assert.assertEquals(page.getSelectedDrinks(), drink, "The drink does not exist");
    }

    @Test(description = "Checking the selection of a drink that is not in the list", priority = 6)
    public void testSelectDrinkDoesNotExist() {
        String drink = "Tea";
        page.selectDrinks(drink);
        Assert.assertEquals(page.getSelectedDrinks(), "", "The drink does not exist");
    }

    @Test(description = "Checking the selection of multiple drinks", priority = 7)
    public void testSelectedCheckboxes() {
        String milk = "Milk";
        String coffee = "Coffee";
        page.selectDrinks(milk);
        page.selectDrinks(coffee);
        Assert.assertEquals(page.getSelectedDrinks(), milk.concat(", ").concat(coffee));
    }

    @Test(description = "Checking the color selection", priority = 8)
    public void testSelectRadioButton() {
        String color = "Yellow";
        page.selectColor(color);

        Assert.assertEquals(page.getSelectedColor(), color, "The color is not selected");
    }

    @Test(description = "Checking for incorrect color selection", priority = 9)
    public void testSelectRadioButtonNotExist() {
        String color = "Brown!";
        page.selectColor(color);

        Assert.assertEquals(page.getSelectedColor(), "", "There must be an empty value");
    }

    @Test(description = "Checking selection drop menu", priority = 10)
    public void testSelectDropdownMenu() {
        String option = "Yes";
        page.selectDropdownMenu("Undecided");
        page.selectDropdownMenu(option);

        Assert.assertEquals(page.getDropdownText(), option, "The item is not selected");
    }

    @Test(description = "Checking the selection of a non-existent item from the drop-down menu", priority = 11)
    public void testSelectDropdownMenuNotExist() {
        String option = "No know";
        page.selectDropdownMenu(option);

        Assert.assertEquals(page.getDropdownText(), "");
    }

    @Test(description = "Email input verification", priority = 12)
    public void testEnterEmail() {
        String email = "Ivanov@gmail.com";
        page.writeToFieldEmail(email);

        Assert.assertEquals(page.getTextEmail(), email, "The email address does not match or is not specified");
    }

    @Test(description = "Checking the number of tools", priority = 13)
    public void testCountTools() {
        int count = 5;
        Assert.assertEquals(page.getCountTools(), count, "Incorrect number of tools specified");
    }

    @Test(description = "Checking to get the name of the instrument with the largest number of characters"
            , priority = 14)
    public void testGetNameElementWithMoreLength() {
        String resultStr = "Katalon Studio";
        String tools = page.getNameToolWithMoreLength();
        Assert.assertEquals(tools, resultStr, "The name of the tool does not match");
    }

    @Test(description = "Counting the number of tools and displaying the tool with the most characters", priority = 15)
    public void testEnterFieldMessage() {
        String textForFieldMessage = "5 Katalon Studio";
        page.writeToFieldMessage();
        Assert.assertEquals(page.getTextFieldMessage(), textForFieldMessage);
    }

}
