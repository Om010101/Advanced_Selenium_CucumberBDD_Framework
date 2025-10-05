package com.om.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    private WebDriver driver;

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    private By usernameField = By.id("username");   // Update with actual ID
    private By passwordField = By.id("password");   // Update with actual ID
    private By loginButton = By.id("loginBtn");     // Update with actual ID
    private By dashboard = By.id("dashboard");      // Update with actual ID

    // Page Actions
    public void enterUsername(String username) {
        driver.findElement(usernameField).sendKeys(username);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }

    public boolean isDashboardVisible() {
        return driver.findElements(dashboard).size() > 0;
    }

    // Combined login method
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }
}
