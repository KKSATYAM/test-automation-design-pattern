package com.seleniumdesiginpattern.factory;

import org.openqa.selenium.WebDriver;

class GoogleFR extends GoogleEnglish{

    public GoogleFR(WebDriver driver) {
        super(driver);
    }

    @Override
    public void launchSite(){
        this.driver.get("https://www.google.com/?hl=fr");
    }
}
