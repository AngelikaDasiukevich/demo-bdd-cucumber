package com.pasnormalstudios;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;

public class LoginSteps {
    private final HomePage homePage = new HomePage(Hooks.getDriver());
    private AccountPage accountPage = new AccountPage(Hooks.getDriver());

    @Given("User open Home page")
    public void userOpenHomePage() {
        homePage.open();
    }

    @Given("User click Accept Cookies Button")
    public void userClickAcceptCookies() {
        homePage.clickAcceptCookies();
    }

    @When("User click Account Button")
    public void userClickAccountButton() {
        homePage.clickAccountButton();
    }

    @Then("Verify Title text is \"Create your International Cycling Club account\"")
    public void verifyTitleText() {
        Assertions.assertEquals("Create your International Cycling Club account", accountPage.getTitleText());
    }
}
