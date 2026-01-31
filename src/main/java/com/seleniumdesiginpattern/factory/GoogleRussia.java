package com.seleniumdesiginpattern.factory;

import org.openqa.selenium.WebDriver;

class GoogleRussia extends GoogleEnglish{

    public GoogleRussia(WebDriver driver) {
        super(driver);
    }

    @Override
    public void launchSite(){
        this.driver.get("https://www.google.com/?hl=RU");
    }
}
