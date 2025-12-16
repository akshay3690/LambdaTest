package com.lambdatest.playground.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class InputFormPage {
	private final WebDriver driver;

	// Locators
	private By nameField = By.id("name");
	private By emailField = By.id("inputEmail4");
	private By passwordField = By.id("inputPassword4");
	private By companyField = By.id("company");
	private By websiteField = By.id("websitename");
	private By countryField = By.name("country");
	private By cityField = By.id("inputCity");
	private By address1Field = By.id("inputAddress1");
	private By address2Field = By.id("inputAddress2");
	private By stateField = By.id("inputState");
	private By zipField = By.id("inputZip");
	private By submitButton = By.xpath("//*[@id='seleniumform']/div[6]/button");

	private By inputFormSubmitLink = By.linkText("Input Form Submit");

	private By successMessage = By.xpath("//*[@id=\"__next\"]/div/section[2]/div/div/div/div/p");
	private WebDriverWait wait;

	public InputFormPage(WebDriver driver) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(60));
	}

	public void fillForm(String name, String email, String pass, String comp, String website, String country,
			String city, String add1, String add2, String state, String zip) {
		driver.findElement(nameField).sendKeys(name);
		driver.findElement(emailField).sendKeys(email);
		driver.findElement(passwordField).sendKeys(pass);
		driver.findElement(companyField).sendKeys(comp);
		driver.findElement(websiteField).sendKeys(website);

		selectCountry(country);

		driver.findElement(cityField).sendKeys(city);
		driver.findElement(address1Field).sendKeys(add1);
		driver.findElement(address2Field).sendKeys(add2);
		driver.findElement(stateField).sendKeys(state);
		driver.findElement(zipField).sendKeys(zip);
	}

	public void submitForm() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		driver.findElement(submitButton).click();
		js.executeScript("window.scrollTo(0, 0);");
	}

	public String getSuccessMessage() {
		return driver.findElement(successMessage).getText();
	}

	public String getErrorMessage() {

		WebElement name = driver.findElement(nameField);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		String message = (String) js.executeScript("return arguments[0].validationMessage;", name);
		return message;

	}

	private void selectCountry(String country) {
		WebElement countryDropdown = driver.findElement(countryField);
		Select dropdown = new Select(countryDropdown);
		dropdown.selectByVisibleText(country);
	}

	public void clickInputForPageLink() {
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(inputFormSubmitLink)));
		driver.findElement(inputFormSubmitLink).click();
	}
}