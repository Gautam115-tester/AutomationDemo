package com.TestNG;
import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
public class TestNGDemo {
	@Test (invocationCount = 3 ,enabled = false )   // test condition
	public void facebook() {
		WebDriver w = new ChromeDriver();
		w.get("https://www.facebook.com/");
		w.findElement(By.id("whoami"));
	}
	@Test (priority = -1)
	public void google() {
		WebDriver w = new ChromeDriver();
		w.get("https://www.google.com/");
	}
}