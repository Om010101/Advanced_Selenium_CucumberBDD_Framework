package com.om.framework.hooks;

import com.om.framework.base.BaseClass;
import com.om.framework.base.DriverFactory;
import com.om.framework.utils.Log;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class Hooks extends BaseClass {

    @Before
    public void setUp(Scenario scenario) {
        Log.startTestCase(scenario.getName());
        Log.info("Initializing WebDriver");
        DriverFactory.initDriver();
        driver = DriverFactory.getDriver();
    }

    @After
    public void tearDown(Scenario scenario) {
        try {
            if (scenario.isFailed()) {
                Log.error("Scenario Failed: " + scenario.getName());
                final byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", "Screenshot of failure");
                Log.info("Screenshot captured for failed scenario");
            }
        } catch (Exception e) {
            Log.error("Exception while taking screenshot: " + e.getMessage());
        } finally {
            Log.info("Quitting WebDriver");
            DriverFactory.quitDriver();
            Log.endTestCase(scenario.getName());
        }
    }

    @Before("@UI")
    public void beforeUITest() {
        Log.info("Setting up UI test environment");
    }

    @After("@UI")
    public void afterUITest() {
        Log.info("Cleaning up UI test environment");
    }

    @Before("@API")
    public void beforeAPITest() {
        Log.info("Setting up API test environment");
    }

    @After("@API")
    public void afterAPITest() {
        Log.info("Cleaning up API test environment");
    }
}