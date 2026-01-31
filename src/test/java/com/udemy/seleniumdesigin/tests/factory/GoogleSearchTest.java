package com.udemy.seleniumdesigin.tests.factory;

import com.seleniumdesiginpattern.factory.GoogleFactory;
import com.seleniumdesiginpattern.factory.GooglePage;
import com.udemy.seleniumdesigin.tests.BaseTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class GoogleSearchTest extends BaseTest {

    private GooglePage googlePage;

    @Test(dataProvider = "getData")
    //@Parameters({"language"})
    public void searchTest(String language,String keyword){
        this.googlePage= GoogleFactory.get(language,driver);
        this.googlePage.launchSite();
        this.googlePage.search(keyword);
        System.out.println(
                this.googlePage.getResultCount()
        );

    }

    @DataProvider
    public Object[][] getData(){
        return new Object[][]{
                {"ENG","selenium"},
                {"SA","docker installation"},
                {"RS","popcoon"},
                {"ES","terraform"},
                {"FR","kubernetes"}
        };
    }
}
