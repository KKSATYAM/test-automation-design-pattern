package com.seleniumdesiginpattern.factory;

import org.openqa.selenium.WebDriver;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

public class GoogleFactory {

    public static final Function<WebDriver, GooglePage> ENG = (d) -> new GoogleEnglish(d);
    public static final Function<WebDriver, GooglePage> SA = (d) -> new GoogleArabic(d);
    public static final Function<WebDriver, GooglePage> RS = (d) -> new GoogleRussia(d);
    public static final Function<WebDriver, GooglePage> ES = (d) -> new GoogleES(d);
    public static final Function<WebDriver, GooglePage> FR = (d) -> new GoogleFR(d);


    public static final Map<String, Function<WebDriver, GooglePage>> MAP = new HashMap<>();

    static {
        MAP.put("ENG", ENG);
        MAP.put("SA", SA);
        MAP.put("RS", RS);
        MAP.put("ES",ES);
        MAP.put("FR",FR);
    }

    public static GooglePage get(String language,WebDriver driver){
        return MAP.get(language).apply(driver);
    }


}
