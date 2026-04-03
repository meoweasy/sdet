package org.example.components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.Optional;

public class Checkbox extends BaseComponent {

    public Checkbox(WebDriver driver, By locator) {
        super(driver, locator);
    }

    public Checkbox select(String value) {
        findByValue(value).ifPresent(el -> {
            if (!el.isSelected()) {
                el.click();
            }
        });
        return this;
    }

    public Checkbox unselect(String value) {
        findByValue(value).ifPresent(el -> {
            if (el.isSelected()) {
                el.click();
            }
        });
        return this;
    }

    public Checkbox selectAll(String... values) {
        for (String value : values) {
            select(value);
        }
        return this;
    }

    public boolean isSelected(String value) {
        return findByValue(value)
                .map(WebElement::isSelected)
                .orElse(false);
    }

    public List<WebElement> getAll() {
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