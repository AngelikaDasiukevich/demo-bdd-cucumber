package com.pasnormalstudios;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
    private final String ACCOUNT_BUTTON = "//span[contains(text(), 'Account')]";
    private final String ACCEPT_COOKIES_BUTTON = "//button[contains(text(), \"Allow all\")]";

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get(URL);
    }

    public void clickAcceptCookies() {
        driver.findElement(By.xpath(ACCEPT_COOKIES_BUTTON)).click();
    }

    public void clickAccountButton() {
        driver.findElement(By.xpath(ACCOUNT_BUTTON)).click();
    }
}
