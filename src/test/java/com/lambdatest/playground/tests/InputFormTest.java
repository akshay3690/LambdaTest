package com.lambdatest.playground.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.lambdatest.playground.pages.InputFormPage;

public class InputFormTest extends BaseTest {
    private InputFormPage inputFormPage;

    @BeforeClass(alwaysRun = true)
    public void initPage() {
        inputFormPage = new InputFormPage(driver);
        driver.get("https://www.lambdatest.com/selenium-playground");
        inputFormPage.clickInputForPageLink();
    }

    @Test(priority=1)
    public void testSubmitEmptyForm() {
    inputFormPage.submitForm();
    Assert.assertEquals(inputFormPage.getErrorMessage(),"Please fill out this field.", "Expected an error message when submitting empty form");
    
 // Adapted to available API: fillForm(name, email, country)
    inputFormPage.fillForm("Test User", "test@example.com", "password", "Campany Name", "website.com", "United States", "Newyork", "Address one", "Address Two", "Texas", "5674321");
    inputFormPage.submitForm();
    Assert.assertEquals(inputFormPage.getSuccessMessage(),"Thanks for contacting us, we will get back to you shortly.","Success message not found after submitting form");

    }
}