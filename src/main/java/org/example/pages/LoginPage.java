package org.example.pages;

import io.qameta.allure.Step;
import org.example.components.*;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class LoginPage extends BasePage {

    private static final String URL = "https://practice-automation.com/form-fields/";

    private final Input usernameInput;
    private final Input passwordInput;
    private final Checkbox drinkCheckbox;
    private final Radio colorRadio;
    private final Dropdown automationQuestionDropdown;
    private final Input emailInput;
    private final TextArea messageTextArea;
    private final ListComponent automationList;
    private final Button submitButton;

    public LoginPage(WebDriver driver) {
        super(driver);
        this.usernameInput = new Input(driver, By.id("name-input"));
        this.passwordInput = new Input(driver, By.cssSelector("input[type='password']"));
        this.emailInput = new Input(driver, By.id("email"));

        this.drinkCheckbox = new Checkbox(driver, By.name("fav_drink"));
        this.colorRadio = new Radio(driver, By.name("fav_color"));
        this.automationQuestionDropdown = new Dropdown(driver, By.id("automation"));
        this.messageTextArea = new TextArea(driver, By.id("message"));
        this.automationList = new ListComponent(
                driver,
                By.cssSelector("#feedbackForm ul"),
                By.xpath("//*[@id=\"feedbackForm\"]/ul/li")
        );
        this.submitButton = new Button(driver, By.id("submit-btn"));
    }

    @Step("Open login page")
    public LoginPage open() {
        driver.get(URL);
        return this;
    }

    @Step("Enter username: {user}")
    public LoginPage enterUsername(String user) {
        usernameInput.setValueAfterClear(user);
        return this;
    }

    @Step("Check username required validation")
    public boolean isUsernameInvalid() {
        return !usernameInput.isValid();
    }

    @Step("Enter password: {pass}")
    public LoginPage enterPassword(String pass) {
        passwordInput.setValueAfterClear(pass);
        return this;
    }

    @Step("Select drink: {drinkValue}")
    public LoginPage selectDrink(String drinkValue) {
        drinkCheckbox.select(drinkValue);
        return this;
    }

    @Step("Select color: {colorValue}")
    public LoginPage selectColor(String colorValue) {
        colorRadio.select(colorValue);
        return this;
    }

    @Step("Take answer on automation question: {answer}")
    public LoginPage answerAutomationQuestion(String answer) {
        automationQuestionDropdown.selectByValue(answer);
        return this;
    }

    @Step("Enter email: {emailValue}")
    public LoginPage enterEmail(String emailValue) {
        emailInput.setValueAfterClear(emailValue);
        return this;
    }

    @Step("Enter message: {messageValue}")
    public LoginPage enterMessage(String messageValue) {
        messageTextArea.setValue(messageValue);
        return this;
    }

    @Step("Enter message on next line: {lines}")
    public LoginPage enterMessageOnNewLine(String... lines) {
        messageTextArea.setValueOnNewLine(lines);
        return this;
    }

    @Step("Get automation list text")
    public List<String> getAutomationListText() {
        return automationList.getItemsText();
    }

    @Step("Click submit btn")
    public String clickSubmitAndGetAlertText() {
        submitButton.click();
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        String text = alert.getText();
        alert.accept();
        return text;
    }

    @Step("Click submit button")
    public LoginPage clickSubmitButton() {
        submitButton.click();
        return this;
    }
}