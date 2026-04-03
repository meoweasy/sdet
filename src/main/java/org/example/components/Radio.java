package org.example.components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.Optional;

public class Radio extends BaseComponent {

    public Radio(WebDriver driver, By locator) {
        super(driver, locator);
    }

    public Radio select(String value) {
        findByValue(value).ifPresent(WebElement::click);
        return this;
    }

    public boolean isSelected(String value) {
        return findByValue(value)
                .map(WebElement::isSelected)
                .orElse(false);
    }

    private List<WebElement> getAll() {
        return driver.findElements(locator);
    }

    private Optional<WebElement> findByValue(String value) {
        return getAll().stream()
                .filter(el -> Optional.ofNullable(el.getDomAttribute("value"))
                        .map(v -> v.equalsIgnoreCase(value))
                        .orElse(false))
                .findFirst();
    }
}
