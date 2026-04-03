package org.example.components;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public abstract class BaseComponent {
    protected final WebDriver driver;
    protected final By locator;
    protected final WebDriverWait wait;

    public BaseComponent(WebDriver driver, By locator) {
        this.driver = driver;
        this.locator = locator;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    protected WebElement element() {
        return driver.findElement(locator);
    }

    protected void click() {
        WebElement el = element();

        scrollToElement(el);

        wait.until(ExpectedConditions.elementToBeClickable(locator));

        try {
            el.click();
        } catch (ElementClickInterceptedException e) {
            jsClick(el);
        }
    }

    protected void scrollToElement(WebElement el) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});",
                el
        );
    }

    protected void jsClick(WebElement el) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();",
                el
        );
    }
}