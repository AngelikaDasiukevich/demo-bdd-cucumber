package com.pasnormalstudios;

import org.openqa.selenium.WebDriver;

public class BasePage {
    protected WebDriver driver;
    protected final String URL = "https://pasnormalstudios.com/uk";

    public BasePage(WebDriver driver) {
        this.driver = driver;
    }
}
