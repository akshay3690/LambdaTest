package com.lambdatest.playground.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.lambdatest.playground.pages.SimpleFormPage;

public class SimpleFormTest extends BaseTest {
    private SimpleFormPage simpleFormPage;

    @BeforeClass(alwaysRun = true)
    public void initPage() {
        simpleFormPage = new SimpleFormPage(driver);
        driver.get("https://www.lambdatest.com/selenium-playground");
        simpleFormPage.clickSimpleFormDemoLink();
    }

    @Test(priority=1)
    public void testUrlContainsSimpleFormDemo() {
    
    Assert.assertTrue(simpleFormPage.isUrlContains("simple-form-demo") || driver.getCurrentUrl().contains("simple-form-demo"), "URL does not contain 'simple-form-demo'");
    
    String message = "Welcome to LambdaTest";
    simpleFormPage.enterMessage(message);
    simpleFormPage.clickShowMessage();
    String displayedMessage = simpleFormPage.getDisplayedMessage();
        Assert.assertEquals(displayedMessage, message, "Displayed message does not match the entered message");
}
}