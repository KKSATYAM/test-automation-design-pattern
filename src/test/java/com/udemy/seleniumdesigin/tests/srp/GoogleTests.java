package com.udemy.seleniumdesigin.tests.srp;

import com.seleniumdesiginpattern.srp.Main.GoogleMainPage;
import com.seleniumdesiginpattern.srp.Result.GoogleResultPage;
import com.udemy.seleniumdesigin.tests.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class GoogleTests extends BaseTest {

    private GoogleMainPage googleMainPage;
    private GoogleResultPage googleResultPage;

    @BeforeTest
    public void setUpPages(){
        this.googleMainPage=new GoogleMainPage(driver);
        this.googleResultPage=new GoogleResultPage(driver);
    }

    @Test(dataProvider = "getData")
    public void googleWorkFlow(String keyword,int index){
        this.googleMainPage.goTo();
        Assert.assertTrue(this.googleMainPage.getSearchWidget().isDisplayed());
        this.googleMainPage.getSearchWidget().search(keyword);

        Assert.assertTrue(this.googleMainPage.getSearchComponent().isDisplayed());
        this.googleMainPage.getSearchComponent().clickSuggestionByIndex(index);

        Assert.assertTrue(this.googleResultPage.getNavigationBar().isDisplayed());
        this.googleResultPage.getSearchWidget().search(keyword);

        Assert.assertTrue(this.googleResultPage.getSearchComponent().isDisplayed());

        this.googleResultPage.getSearchComponent().clickSuggestionByIndex(index);

        this.googleResultPage.getNavigationBar().goToVideos();

        System.out.println(
                this.googleResultPage.getResultStat().getStat()
        );





    }

    @DataProvider
    public Object[][] getData(){
        return new Object[][]{
            {"docker",3},
            {"golang",2}
        };
    }

}
