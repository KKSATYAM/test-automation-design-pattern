package com.seleniumdesiginpattern.srp.common;

import com.google.common.util.concurrent.Uninterruptibles;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

public class SearchWidget extends AbstractComponent {

    @FindBy(name = "q")
    public WebElement searchBox;

    public SearchWidget(final WebDriver driver) {
        super(driver);
    }

    public void search(String text) {
        this.searchBox.clear();
        for(char ch: text.toCharArray()){
            Uninterruptibles.sleepUninterruptibly(Duration.ofMillis(100));
            this.searchBox.sendKeys(ch+"");
        }
    }


    @Override
    public boolean isDisplayed() {

        return this.wait.until(driver -> this.searchBox.isDisplayed());
    }
}
