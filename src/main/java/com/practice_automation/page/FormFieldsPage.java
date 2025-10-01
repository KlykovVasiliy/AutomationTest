package com.practice_automation.page;

import com.practice_automation.config.WebDriverUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class FormFieldsPage extends BasePage {

    @FindBy(id = "name-input")
    private WebElement fieldName;

    @FindBy(xpath = "//input[@type='password']")
    private WebElement fieldPassword;

    @FindBy(css = "input[name='fav_drink']")
    private List<WebElement> listFavDrink;


    @FindBy(xpath = "//input[@type='radio' and @name='fav_color' and @value='Red']")
    private WebElement radioRed;

    @FindBy(xpath = "//input[@type='radio' and @name='fav_color' and @value='Blue']")
    private WebElement radioBlue;

    @FindBy(xpath = "//input[@type='radio' and @name='fav_color' and @value='Yellow']")
    private WebElement radioYellow;

    @FindBy(xpath = "//input[@type='radio' and @name='fav_color' and @value='Green']")
    private WebElement radioGreen;

    @FindBy(xpath = "//input[@type='radio' and @name='fav_color' and @value='#FFC0CB']")
    private WebElement radioFFC0CB;


    @FindBy(id = "automation")
    private WebElement dropMenu;

    @FindBy(id = "email")
    private WebElement fieldEmail;

    @FindBy(id = "message")
    private WebElement messageField;

    @FindBy(id = "submit-btn")
    private WebElement submitButton;


    private final List<WebElement> listFavColor = new ArrayList<>();

    public FormFieldsPage(WebDriver driver) {
        super(driver);
    }

    private void initFavoriteColor() {
        listFavColor.add(radioRed);
        listFavColor.add(radioBlue);
        listFavColor.add(radioYellow);
        listFavColor.add(radioGreen);
        listFavColor.add(radioFFC0CB);

    }

    public FormFieldsPage writeToFieldName(String text) {
        setText(fieldName, text);
        return this;
    }

    public String getTextFieldName() {
        return getText(fieldName);
    }

    public FormFieldsPage writeToFieldPassword(String text) {
        setText(fieldPassword, text);
        return this;
    }

    public String getTextPassword() {
        return getText(fieldPassword);
    }

    public FormFieldsPage selectDrinks(String text) {
        listFavDrink = driver.findElements(By.cssSelector("input[name='fav_drink']"));
        for (WebElement element : listFavDrink) {
            if ((!element.isSelected()) && (Objects.equals(element.getAttribute("value"), text))) {
                WebDriverUtils.clickElement(driver, element);
            }
        }
        return this;
    }

    public String getSelectedDrinks() {
        List<String> list = new ArrayList<>();
        for (WebElement element : listFavDrink) {
            if (element.isSelected()) {
                list.add(element.getAttribute("value"));
            }
        }
        return String.join(", ", list);
    }

    public FormFieldsPage selectColor(String color) {
        initFavoriteColor();
        for (WebElement element : listFavColor) {
            if (Objects.equals(element.getAttribute("value"), color)) {
                WebDriverUtils.clickElement(driver, element);
            }
        }
        return this;
    }

    public String getSelectedColor() {
        String color = "";
        for (WebElement element : listFavColor) {
            if (element.isSelected()) {
                color = element.getAttribute("value");
            }
        }
        return color;
    }

    public FormFieldsPage selectDropdownMenu(String elementMenu) {
        Select select = new Select(dropMenu);
        try {
            select.selectByVisibleText(elementMenu);
        } catch (NoSuchElementException e) {
            System.out.println("The selected item from dropdown menu does not exist");
            e.printStackTrace();
        }

        return this;
    }

    public String getDropdownText() {
        Select select = new Select(dropMenu);
        return select.getFirstSelectedOption().getText();
    }


    public FormFieldsPage writeToFieldEmail(String email) {
        setText(fieldEmail, email);
        return this;
    }

    public String getTextEmail() {
        return fieldEmail.getAttribute("value");
    }

    public String getNameToolWithMoreLength() {
        By ulLocator = By.xpath("//*[@id=\"feedbackForm\"]/ul/li");
        List<WebElement> elements = driver.findElements(ulLocator);
        String returnNameTool = "";
        for (WebElement element : elements) {
            if (element.getText().length() > returnNameTool.length()) {
                returnNameTool = element.getText();
            }
        }
        return returnNameTool;
    }

    public Integer getCountTools() {
        By ulLocator = By.xpath("//*[@id=\"feedbackForm\"]/ul/li");
        return driver.findElements(ulLocator).size();
    }

    public FormFieldsPage writeToFieldMessage() {
        String text = String.valueOf(getCountTools()).concat(" ").concat(getNameToolWithMoreLength());
        setText(messageField, text);
        return this;
    }

    public String getTextFieldMessage() {
        return getText(messageField);
    }

    public void clickButtonSubmit() {
        WebDriverUtils.clickElement(driver, submitButton);
    }

}
