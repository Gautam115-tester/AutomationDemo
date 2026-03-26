package com.TestNG;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.KeywordDrivenFramework.FlipkartRepo;
public class Annotations {
	WebDriver w;
	FlipkartRepo repo;
	@BeforeClass
	public void launchBrowser() {
		 w= new ChromeDriver();
	}	
	@BeforeMethod  //		pre - condition  // @test
	public void openSite() {	
			repo = new FlipkartRepo(w);
			w.get("https://www.flipkart.com/");
	}
	@Test (priority = 1)   // test condition
	public void search() {
		repo.search("mobile"); 
	}
	@Test (priority = 2, enabled = true)   
	public void product() throws Exception {
		repo.search("Mobile");
		repo.product();
		Thread.sleep(2000);	
	}
	@AfterClass
	public void closeBrowser() {	
		w.quit();
	}
	

}
