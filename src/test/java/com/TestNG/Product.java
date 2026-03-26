package com.TestNG;
import java.util.Set;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.KeywordDrivenFramework.FlipkartRepo;
public class Product {

	WebDriver w;
	FlipkartRepo repo;
	String ma;
	@BeforeClass   // one time 
	public void launchBrowser() throws Exception {
		w = new ChromeDriver();
		w.get("https://www.flipkart.com/");
	}
	
	@BeforeMethod  // @test again execute everytime
	public void selectProduct() throws Exception {
		repo = new FlipkartRepo(w);
		repo.search("mobile");
		repo.product();
		Thread.sleep(2000);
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
	@Test(priority = 3)
	
	public void Colour() throws Exception{
		Thread.sleep(2000);
		repo.colour2();
	}
	
	@AfterMethod // post condition --> multiple time After every @ test
	public void tabCloseAndSwitch() throws Exception {
		Thread.sleep(2000);
		w.close();
		w.switchTo().window(ma);
		w.navigate().back();
	}
	@AfterClass  // post condition --> one time
	public void Quit() {
		w.quit();
	}
	
	
	
	

}
