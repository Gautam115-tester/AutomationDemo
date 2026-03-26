package com.TestNG;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.KeywordDrivenFramework.FlipkartRepo;

public class FlipkartTest {
	WebDriver w;
	FlipkartRepo repo;
	String ma;
	@BeforeSuite
	public void launchBrowser() throws Exception {
		w = new ChromeDriver();
		Thread.sleep(2000);
	}
	@BeforeTest
	public void NavigateFlipkart() throws Exception {
		w.get("https://www.flipkart.com/");
		Thread.sleep(2000);
	}
	@BeforeClass
	public void product() throws Exception {
		repo = new FlipkartRepo(w);
		repo.search("mobile");
		repo.product();
		Thread.sleep(2000);
	}
	@BeforeMethod
	public void windowHandling() {
		String main = w.getWindowHandle();
		ma = main;
		Set<String> multi = w.getWindowHandles();
		for (String m : multi) {
			if (!m.equals(main)) {
				w.switchTo().window(m);
			}
		}
	}
	
	@Test (priority = 1)
	public void AddToCart() throws Exception {
		Thread.sleep(2000);
		repo.addToCart();
	}
	
	@Test (priority = 2)
	public void buyNow() throws Exception {
		Thread.sleep(2000);
		repo.buyNow();
	}
	
	@ AfterMethod
	public void SwitchToMainWindow() throws Exception {
		Thread.sleep(2000);
		w.switchTo().window(ma);
	}
	@AfterClass
	public void NavigateToFlipkart() throws Exception {
		Thread.sleep(2000);
		w.navigate().back();
	}
	@AfterTest
	public void NavigateToLocalPage() throws Exception {
		Thread.sleep(2000);
		w.navigate().back();
	}
	@AfterSuite
	public void CloseBrowser() throws Exception {
		Thread.sleep(2000);
		w.quit();
	}
	
	
	

}
