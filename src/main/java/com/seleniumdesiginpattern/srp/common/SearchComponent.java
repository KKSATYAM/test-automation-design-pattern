package com.seleniumdesiginpattern.srp.common;

import com.google.common.util.concurrent.Uninterruptibles;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;
import java.util.List;

public class SearchComponent extends AbstractComponent {

    @FindBy(css = "div.wM6W7d span")
    private List<WebElement> suggestions;

    public SearchComponent(final WebDriver driver) {
        super(driver);
    }

    public void clickSuggestionByIndex(int index) {
        Uninterruptibles.sleepUninterruptibly(Duration.ofSeconds(5));
        this.suggestions.get(index - 1).click();
    }


    @Override
    public boolean isDisplayed() {
        return this.wait.until((driver) -> this.suggestions.size() > 5);
    }
}
