package org.example.components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Button extends BaseComponent {

    public Button(WebDriver driver, By locator) {
        super(driver, locator);
    }

    public void click() {
        super.click();
    }
}