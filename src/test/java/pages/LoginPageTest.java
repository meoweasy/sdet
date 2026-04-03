package pages;

import common.BaseTest;
import jdk.jfr.Name;
import org.example.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Comparator;
import java.util.List;

public class LoginPageTest extends BaseTest {

    @Test
    @Name("Positive: filling in all fields and submitting the form")
    public void form_submit_success() {
        LoginPage page = new LoginPage(driver)
                .open()
                .enterUsername("Anna")
                .enterPassword("123")
                .selectDrink("Milk")
                .selectDrink("Coffee")
                .selectColor("Yellow")
                .answerAutomationQuestion("yes")
                .enterEmail("meowweasy@mail.ru");

        List<String> automationItems = page.getAutomationListText();
        String joinedItems = String.join(", ", automationItems);
        String longestItem = automationItems.stream()
                .max(Comparator.comparingInt(String::length))
                .orElse("");

        String alertText = page
                .enterMessage(joinedItems)
                .enterMessageOnNewLine("The longest item from the Automation tools list: " + longestItem)
                .clickSubmitAndGetAlertText();

        Assert.assertTrue(alertText.contains("Message received!"));
    }

    @Test
    @Name("Negative: submit form without username")
    public void form_submit_nameRequired() {
        LoginPage page = new LoginPage(driver)
                .open();

        page.clickSubmitButton();

        Assert.assertTrue(page.isUsernameInvalid());
    }

    @Test
    @Name("Positive: minimal fill form")
    public void form_submit_minimalValid() {
        String alertText = new LoginPage(driver)
                .open()
                .enterUsername("Anna")
                .clickSubmitAndGetAlertText();

        Assert.assertTrue(alertText.contains("Message received!"));
    }
}
