package com.lambdatest.playground.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SimpleFormPage {
	private final WebDriver driver;

	// Locators
	private By messageInput = By.id("user-message");
	private By showMessageButton = By.id("showInput");
	private By displayedMessage = By.id("message");
	private By simpleFormDemoLink = By.linkText("Simple Form Demo");
	private WebDriverWait wait;

	public SimpleFormPage(WebDriver driver) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(60));
	}

	public void enterMessage(String message) {
		driver.findElement(messageInput).sendKeys(message);
	}

	public void clickShowMessage() {
		driver.findElement(showMessageButton).click();
	}

	public String getDisplayedMessage() {
		return driver.findElement(displayedMessage).getText();
	}

	public boolean isUrlContains(String text) {
		return driver.getCurrentUrl().contains(text);
	}

	public void clickSimpleFormDemoLink() {
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(simpleFormDemoLink)));
		driver.findElement(simpleFormDemoLink).click();
	}
}