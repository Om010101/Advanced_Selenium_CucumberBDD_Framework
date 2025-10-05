package com.om.framework.stepdefs;

import com.om.framework.base.BaseClass;
import com.om.framework.pages.LoginPage;
import io.cucumber.java.en.*;

import static org.testng.Assert.assertTrue;

public class LoginStepDefs extends BaseClass {

    private LoginPage loginPage;

    @Given("user launches the browser")
    public void user_launches_the_browser() {
        loginPage = new LoginPage(driver);  // Use driver from BaseClass
    }

    @When("user opens the application")
    public void user_opens_the_application() {
        // BaseClass already opens baseUrl
    }

    @When("user enters valid username and password")
    public void user_enters_valid_username_and_password() {
        loginPage.login("testuser", "password123"); // Example credentials
    }

    @Then("user should be logged in successfully")
    public void user_should_be_logged_in_successfully() {
        assertTrue(loginPage.isDashboardVisible(), "Dashboard not visible, login failed!");
    }
}
