package org.example.components;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class Input extends BaseComponent {

    public Input(WebDriver driver, By locator) {
        super(driver, locator);
    }

    public Input setValue(String text) {
        element().sendKeys(text);
        return this;
    }

    public Input clear() {
        element().clear();
        return this;
    }

    public Input setValueAfterClear(String text) {
        return clear().setValue(text);
    }

    public boolean isRequired() {
        return Boolean.parseBoolean(element().getDomAttribute("required"));
    }

    public boolean isValid() {
        return (Boolean) ((JavascriptExecutor) driver)
                .executeScript("return arguments[0].checkValidity();", element());
    }

    public String validationMessage() {
        return element().getDomProperty("validationMessage");
    }
}