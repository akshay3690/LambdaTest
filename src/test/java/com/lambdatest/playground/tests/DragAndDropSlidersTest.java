package com.lambdatest.playground.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.lambdatest.playground.pages.DragAndDropSlidersPage;

public class DragAndDropSlidersTest extends BaseTest {
    private DragAndDropSlidersPage slidersPage;

    @BeforeClass(alwaysRun = true)
    public void initPage() {
        slidersPage = new DragAndDropSlidersPage(driver);
        driver.get("https://www.lambdatest.com/selenium-playground");
        slidersPage.clickDragAndDropLink();
    }

    @Test(priority=1)
    public void testDragAndDropSlider() {
    slidersPage.dragSliderToValue();
    Assert.assertEquals(slidersPage.getSliderValue(), 95, "Slider value did not match expected value.");
    }
}