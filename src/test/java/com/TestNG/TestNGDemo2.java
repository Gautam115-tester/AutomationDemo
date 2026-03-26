package com.TestNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestNGDemo2 {
	
	@Test(priority = 1)
	public void amazon() {
		WebDriver w = new ChromeDriver();
		w.get("https://www.amazon.in/");
	}
	
	@Test (priority = 0, invocationCount = 5, enabled = false)  // test condition.
	public void flipkart() {
		WebDriver w = new ChromeDriver();
		w.get("https://www.flipkart.com/");
	}

}
