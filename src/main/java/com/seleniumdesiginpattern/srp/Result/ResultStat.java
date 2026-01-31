package com.seleniumdesiginpattern.srp.Result;

import com.seleniumdesiginpattern.srp.common.AbstractComponent;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class ResultStat extends AbstractComponent {

    @FindBy(css="h3.LC20lb")
    private List<WebElement> stat;

    public ResultStat(WebDriver driver) {
        super(driver);
    }

    public String getStat(){
        return this.stat.get(0).getText();
    }


    @Override
    public boolean isDisplayed() {
        return this.wait.until(driver -> this.stat.size()>2);
    }
}
