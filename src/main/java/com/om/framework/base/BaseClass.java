package com.om.framework.base;

import com.om.framework.utils.ConfigReader;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;

public class BaseClass {

    protected WebDriver driver;

    @Before
    public void setUp() {
        // Initialize WebDriver
        DriverFactory.initDriver();
        driver = DriverFactory.getDriver();

        // Open the base URL
        driver.get(ConfigReader.get("baseUrl"));
        driver.manage().window().maximize();
    }

    @After
    public void tearDown() {
        if (driver != null) {
            DriverFactory.quitDriver();
        }
    }
}
