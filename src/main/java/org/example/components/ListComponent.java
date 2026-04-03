package org.example.components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class ListComponent extends BaseComponent {

    private final By itemLocator;

    public ListComponent(WebDriver driver, By locator, By itemLocator) {
        super(driver, locator);
        this.itemLocator = itemLocator;
    }

    private List<WebElement> getItems() {
        return driver.findElement(locator).findElements(itemLocator);
    }

    public List<String> getItemsText() {
        return getItems().stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    public int size() {
        return getItems().size();
    }
}