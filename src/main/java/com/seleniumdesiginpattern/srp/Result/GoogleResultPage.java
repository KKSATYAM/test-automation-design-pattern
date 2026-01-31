package com.seleniumdesiginpattern.srp.Result;

import com.seleniumdesiginpattern.srp.common.SearchComponent;
import com.seleniumdesiginpattern.srp.common.SearchWidget;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class GoogleResultPage {

    private SearchWidget searchWidget;
    private SearchComponent searchComponent;
    private NavigationBar navigationBar;
    private ResultStat resultStat;

    public GoogleResultPage(final WebDriver driver){
        this.searchWidget= PageFactory.initElements(driver,SearchWidget.class);
        this.searchComponent=PageFactory.initElements(driver,SearchComponent.class);
        this.navigationBar= PageFactory.initElements(driver, NavigationBar.class);
        this.resultStat=PageFactory.initElements(driver, ResultStat.class);
    }

    public SearchWidget getSearchWidget(){
        return this.searchWidget;
    }

    public SearchComponent getSearchComponent() {
        return this.searchComponent;
    }

    public NavigationBar getNavigationBar() {
        return this.navigationBar;
    }

    public ResultStat getResultStat() {
        return this.resultStat;
    }
}

