package com.seleniumdesiginpattern.srp.Result;

import com.seleniumdesiginpattern.srp.common.AbstractComponent;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class NavigationBar extends AbstractComponent {

    @FindBy(css = "div.GG4mbd")
    private WebElement bar;

    @FindBy(xpath = "//span[@class='R1QWuf' and contains(text(),'Videos')]")
    private WebElement Videos;

    @FindBy(xpath = "//span[@class='R1QWuf' and contains(text(),'Forums')]")
    private WebElement Forums;

    @FindBy(xpath = "//span[@class='R1QWuf' and contains(text(),'All')]")
    private WebElement All;

    public NavigationBar(final WebDriver driver) {
        super(driver);
    }

    public void goToAll() {
        this.All.click();
    }

    public void goToVideos() {
        this.Videos.click();
    }

    public void goToForums() {
        this.Forums.click();
    }

    @Override
    public boolean isDisplayed() {
        return this.wait.until(driver -> this.bar.isDisplayed());
    }
}
