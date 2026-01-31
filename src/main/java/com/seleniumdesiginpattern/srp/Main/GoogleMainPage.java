package com.seleniumdesiginpattern.srp.Main;

import com.seleniumdesiginpattern.srp.common.SearchComponent;
import com.seleniumdesiginpattern.srp.common.SearchWidget;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class GoogleMainPage {

    private WebDriver driver;
    private SearchWidget searchWidget;
    private SearchComponent searchComponent;

    public GoogleMainPage(final WebDriver driver){
        this.driver=driver;
        this.searchWidget= PageFactory.initElements(driver,SearchWidget.class);
        this.searchComponent=PageFactory.initElements(driver,SearchComponent.class);
    }

    public void goTo() {
        this.driver.get("https://www.google.com");
    }

    public SearchWidget getSearchWidget(){
        return this.searchWidget;
    }

    public SearchComponent getSearchComponent() {
        return searchComponent;
    }
}
