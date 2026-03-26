package com.TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Assertion {
	
	@Test
	public void Flipkart() {
		/*
		 * 1. hard assertion
		 * 2. soft assertion
		 */
		WebDriver w = new ChromeDriver();
		w.get("https://www.flipkart.com/");
		w.findElement(By.name("q")).sendKeys("Mobile" , Keys.ENTER);
//		String exp_title = "Mobile- Buy Products Online at Best Price in India - All Categories ";
//		String act_title = w.getTitle();
////		hard assertion
//		Assert.assertEquals(act_title, exp_title);
//		w.navigate().back();
//		String homepage_exp_title = "Online Shopping Site for Mobiles, Electronics, Furniture, Grocery, Lifestyle, Books & More. Best Offers!";
//		String homepage_act_title = w.getTitle();
//		Assert.assertEquals(homepage_act_title, homepage_exp_title);
		
		String exp_title = "Mobile- Buy Products Online at Best Price in India - All Categories ";
		String act_title = w.getTitle();
//		soft assertion
		SoftAssert soft = new SoftAssert();
		soft.assertEquals(act_title, exp_title);
		w.navigate().back();
		String homepage_exp_title = "Online Shopping Site for Mobiles, Electronics, Furniture, Grocery, Lifestyle, Books & More.";
		String homepage_act_title = w.getTitle();
		
		soft.assertEquals(homepage_act_title, homepage_exp_title);
		
		soft.assertAll();
		
		
	}
	

}
