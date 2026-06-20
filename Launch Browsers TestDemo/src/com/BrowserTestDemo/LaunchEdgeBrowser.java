package com.BrowserTestDemo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class LaunchEdgeBrowser {

	public static void main(String[] args) {
		// WebDriver driver = new FirefoxDriver();
		WebDriver driver = new EdgeDriver();
		driver.get("https://profile.brightest.org/accounts/signup/");
		driver.manage().window().maximize();
		String URL = driver.getCurrentUrl();
		System.out.println(URL);
		String Title = driver.getTitle();
		System.out.println(Title);
		// driver.manage().window().minimize();
	}

	public void FirefoxBrowserTest() {
		WebDriver driver = new FirefoxDriver();
		driver.get("https://profile.brightest.org/accounts/signup/");
		driver.manage().window().maximize();
		String URL = driver.getCurrentUrl();
		System.out.println(URL);
		String Title = driver.getTitle();
		System.out.println(Title);
		// driver.manage().window().minimize();
	}
}
