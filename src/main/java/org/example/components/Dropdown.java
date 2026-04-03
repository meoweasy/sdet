package org.example.components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown extends BaseComponent {

    public Dropdown(WebDriver driver, By locator) {
        super(driver, locator);
    }

    public Dropdown selectByValue(String value) {
        new Select(element()).selectByValue(value);
        return this;
    }
}