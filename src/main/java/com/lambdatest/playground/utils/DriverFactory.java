package com.lambdatest.playground.utils;

import java.net.URL;
import java.time.Duration;
import java.util.HashMap;

import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.safari.SafariOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {
	// Note: this factory returns a driver for the calling thread. Tests should
	// manage drivers per-thread.
	private static final ThreadLocal<WebDriver> threadDriver = new ThreadLocal<>();

	@SuppressWarnings("deprecation")
	public static WebDriver getDriver(String browser, String platform, String browserVersion) throws Exception {
		WebDriver driver = threadDriver.get();
		if (driver == null) {
		    String useRemote = System.getenv("USE_REMOTE");
		    if (useRemote != null && useRemote.equalsIgnoreCase("true")) {
		        String ltUser = System.getenv("LT_USERNAME");
		        String ltKey = System.getenv("LT_ACCESS_KEY");
		        if (ltUser == null || ltKey == null) {
		            throw new IllegalStateException("LambdaTest credentials not found in LT_USERNAME / LT_ACCESS_KEY");
		        }

		        // Pick the right Options class based on browser
		        MutableCapabilities browserOptions;
		        switch (browser.toLowerCase()) {
		            case "chrome":
		                browserOptions = new ChromeOptions();
		                break;
		            case "firefox":
		                browserOptions = new FirefoxOptions();
		                break;
		            case "edge":
		                browserOptions = new EdgeOptions();
		                break;
		            case "safari":
		                browserOptions = new SafariOptions();
		                break;
		            default:
		                throw new IllegalArgumentException("Browser not supported: " + browser);
		        }

		        browserOptions.setCapability("platformName", platform);       // e.g. "Windows 10" or "macOS Catalina"
		        browserOptions.setCapability("browserVersion", browserVersion); // e.g. "latest"

		        // LambdaTest specific options
		        HashMap<String, Object> ltOptions = new HashMap<>();
		        ltOptions.put("username", ltUser);
		        ltOptions.put("accessKey", ltKey);
		        ltOptions.put("project", "lamdatest-selenium");
		        ltOptions.put("name", "LambdaTest - " + browser + " on " + platform);
		        ltOptions.put("selenium_version", "4.38.0");
		        ltOptions.put("w3c", true);
		        ltOptions.put("plugin", "java-testNG");
		        ltOptions.put("visual", true);
		        ltOptions.put("video", true);
		        ltOptions.put("network", true);
		        ltOptions.put("accessibility", true);

		        browserOptions.setCapability("LT:Options", ltOptions);

		        String hub = System.getenv("LT_HUB_URL");
		        if (hub == null || hub.isEmpty()) {
		            hub = "https://" + ltUser + ":" + ltKey + "@hub.lambdatest.com/wd/hub";
		        }

		        driver = new RemoteWebDriver(new URL(hub), browserOptions);
		    } else {
				// Local drivers with WebDriverManager
				switch (browser.toLowerCase()) {
				case "chrome":
					WebDriverManager.chromedriver().setup();
					driver = new ChromeDriver();
					break;
				case "firefox":
					WebDriverManager.firefoxdriver().setup();
					driver = new FirefoxDriver();
					break;
				case "edge":
					WebDriverManager.edgedriver().setup();
					driver = new EdgeDriver();
					break;
				case "safari":
				    SafariOptions safariOptions = new SafariOptions();
				    driver = new SafariDriver(safariOptions);
				    break;
				default:
					throw new IllegalArgumentException("Browser not supported: " + browser);
				}
			}

			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			threadDriver.set(driver);
		}
		return threadDriver.get();
	}

	public static void quitDriver() {
		WebDriver driver = threadDriver.get();
		if (driver != null) {
			driver.quit();
			threadDriver.remove();
		}
	}
}
