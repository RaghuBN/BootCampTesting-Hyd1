package com.AlertsDemo.Test;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import utility.Helper;

public class DemoAlerts {
	@Test
	public void TestPopups() throws Exception {
		WebDriver driver = Helper.startBrowser("GC");
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");		
		driver.findElement(By.name("proceed")).click(); // click on Go btn
		Thread.sleep(5000);
		
		Alert alert = driver.switchTo().alert();
		System.out.println(alert.getText());
		
		String text = alert.getText();
		
		if (text.equals("Please enter a valid Raghu")) {
			System.out.println("Correct Alert message");
		} else {
			System.out.println("In-Correct Alert message");
		}
		alert.accept(); // click on OK btn
		// alert.dismiss(); //click on cancel btn
	}
}
