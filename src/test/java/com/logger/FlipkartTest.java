package com.logger;

import java.util.Set;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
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
	Logger log;
	@BeforeSuite
	public void launchBrowser() throws Exception {
		log = LogManager.getFormatterLogger();
		w = new ChromeDriver();
		log.info("Chrome browser has been launch");
		Thread.sleep(2000);
	}
	@BeforeTest
	public void NavigateFlipkart() throws Exception {
		w.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		log.info("Browser has been navigate to flipkart site.");
	}
	@BeforeClass
	public void product() throws Exception {
		repo = new FlipkartRepo(w);
		repo.search("mobile");
		log.info("User search an product called as mobile.");
		repo.product();
		log.info("user has selected an mobile as a product.");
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
		log.info("selected product has been added to the cart.");
	}
	
	@Test (priority = 2)
	public void buyNow() throws Exception {
		Thread.sleep(2000);
		repo.buyNow();
		log.info("selected product has been buying by the user.");
		
	}
	
	@ AfterMethod
	public void SwitchToMainWindow() throws Exception {
		
		Thread.sleep(2000);
		w.navigate().back();
		
		Thread.sleep(2000);
		w.switchTo().window(ma);
		
	}
	@AfterClass
	public void NavigateToFlipkart() throws Exception {
		Thread.sleep(2000);
		w.navigate().back();
		log.info("User navigate to back page (Flipkart home).");
	}
	@AfterTest
	public void NavigateToLocalPage() throws Exception {
		Thread.sleep(2000);
		w.navigate().back();
		log.info("User navigate to back page (Local page).");
	}
	@AfterSuite
	public void CloseBrowser() throws Exception {
		Thread.sleep(2000);
		w.quit();
		log.info("browser has been close completely.");
	}
	
	
	

}
