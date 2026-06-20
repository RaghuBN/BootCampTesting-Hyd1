package com.seleniumTesting;

import org.openqa.selenium.chrome.ChromeDriver;

public class getTitleDemo {

	public static void main(String[] args) {		
		ChromeDriver driver = new ChromeDriver();
		driver.get("http://altoro.testfire.net/login.jsp");
        driver.manage().window().maximize();
        String Title = driver.getTitle();
        System.out.println(Title);
        driver.quit();
	}
}
