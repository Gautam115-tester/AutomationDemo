package com.TestNG;

import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.AssertJUnit;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.AssertJUnit;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Flipkart {
WebDriver w;
    @Parameters("browser")
	@BeforeClass
	public void launchBrowser(String browser) {
		if (browser.equalsIgnoreCase("Chrome")) {
			w = new ChromeDriver();
		}else if (browser.equalsIgnoreCase("Firefox")) {
			w = new FirefoxDriver();
		}
	}
	@BeforeMethod
	public void navigateToflipkartSite() {
		w.get("https://www.flipkart.com/");
	}
	@Test(dataProviderClass = DataForTesting.class,dataProvider = "search")
	public void search(String search,String expected_title) throws Exception {
		w.findElement(By.name("q")).sendKeys(search,Keys.ENTER);
		Thread.sleep(2000);
		AssertJUnit.assertEquals(w.getTitle(), expected_title);
	}
	@AfterClass
	public void closeBrowser() {
		w.close();
	}
	
}
