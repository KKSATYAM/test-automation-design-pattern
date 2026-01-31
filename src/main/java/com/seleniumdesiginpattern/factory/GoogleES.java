package com.seleniumdesiginpattern.factory;

import org.openqa.selenium.WebDriver;

 class GoogleES extends GoogleEnglish{

    public GoogleES(WebDriver driver) {
        super(driver);
    }

    @Override
    public void launchSite(){
        this.driver.get("https://www.google.com/?hl=es");
    }
}
