package com.javapractice.tests.step_definitions;
import io.cucumber.java.en.*;
import com.javapractice.framework.pages.LoginPage;
import com.javapractice.framework.utils.SecretReader;
import com.javapractice.tests.hooks.TestContext;

import static org.testng.Assert.assertTrue;

public class LoginStepDefinitions {
    private TestContext context;

    public LoginStepDefinitions(TestContext context) {
        this.context = context;
    }
    @Given("the user is on the login page")
    public void userOnLoginPage() {
        context.driver.get("https://eventhub.rahulshettyacademy.com/login");
        context.loginPage = new LoginPage(context.driver);
    }

    @When("the user enters valid username and password")
    public void enterCredentials() {
        String username = SecretReader.getProperty("TEST_USERNAME");
        String password = SecretReader.getProperty("TEST_PASSWORD");
        
        context.loginPage.login(username, password);
    }

    @Then("the user should be redirected to the homepage")
    public void verifyHomepage() {
        assertTrue(context.loginPage.isHomeVisible(), "The Home button was not visible on the page");
    }
}