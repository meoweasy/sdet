package org.example.components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TextArea extends BaseComponent {

    public TextArea(WebDriver driver, By locator) {
        super(driver, locator);
    }

    public TextArea setValue(String text) {
        element().sendKeys(text);
        return this;
    }

    public TextArea clear() {
        element().clear();
        return this;
    }

    public TextArea setValueAfterClear(String text) {
        return clear().setValue(text);
    }

    public TextArea setValueOnNewLine(String... lines) {
        String text = String.join("\n", lines);
        element().sendKeys(text);
        return this;
    }
}
