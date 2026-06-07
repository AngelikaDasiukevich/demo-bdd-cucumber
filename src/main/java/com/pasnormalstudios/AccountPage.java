package com.pasnormalstudios;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccountPage extends BasePage {
    private final String TITLE = "//h2[contains(@class, 'mb-6')]";

    public AccountPage(WebDriver driver) {
        super(driver);
    }

    public String getTitleText() {
        return driver.findElement(By.xpath(TITLE)).getText();
    }
}
