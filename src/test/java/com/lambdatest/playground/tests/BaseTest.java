package com.lambdatest.playground.tests;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import com.lambdatest.playground.utils.DriverFactory;

public class BaseTest {
    protected WebDriver driver;

    @BeforeMethod
	@Parameters({"browser", "platform", "browserVersion"})
    @BeforeClass(alwaysRun = true)
    public void setUp(String browser, String platform, String browserVersion) throws Exception {
        // DriverFactory will decide local vs remote based on USE_REMOTE env var
        driver = DriverFactory.getDriver(browser, platform, browserVersion);
        try {
            driver.manage().window().maximize();
            
        } catch (Exception ignore) {
            // Some remote drivers (e.g., Safari on macOS) may not support maximize; ignore
        }
    }

    @AfterMethod
	@AfterClass(alwaysRun = true)
    public void tearDown() {
    	DriverFactory.quitDriver();
    }
}