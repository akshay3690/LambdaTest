package com.lambdatest.playground.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DragAndDropSlidersPage {
    private WebDriver driver;

//    private By dragAndDropLink = By.linkText("Drag & Drop Sliders");
    private By dragAndDropLink = By.xpath("//a[text()='Drag & Drop Sliders']");
    private By slider = By.xpath("//*[@id='slider3']/div/input");
    private By range = By.xpath("//*[@id='rangeSuccess']");
    private WebDriverWait wait;

    public DragAndDropSlidersPage(WebDriver driver) {
        this.driver = driver;
        wait= new WebDriverWait(driver, Duration.ofSeconds(60));
    }

    public void dragSliderToValue() {
        WebElement sliderElement = driver.findElement(slider);
        WebElement outPut = driver.findElement(range);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript(
            "arguments[0].value=95;" +
            "arguments[0].dispatchEvent(new Event('input'));" +
            "document.getElementById('rangeSuccess').textContent = arguments[0].value;",
            sliderElement
        );
    }

    public int getSliderValue() {
        return Integer.parseInt(driver.findElement(range).getText());
    }

	public void clickDragAndDropLink() {
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(dragAndDropLink)));
		driver.findElement(dragAndDropLink).click();
	}
    
    
}