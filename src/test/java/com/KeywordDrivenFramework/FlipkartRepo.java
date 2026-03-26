package com.KeywordDrivenFramework;
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
public class FlipkartRepo {
	public FlipkartRepo(WebDriver wd) {
		PageFactory.initElements(wd, this);
	}
//	 Elements 
	@FindBy(name = "q") 
	private WebElement search;
	@FindBy(className = "CGtC98")
	private WebElement product1;
	@FindBy(className = "VJA3rP")
	private WebElement product2;
	@FindBy(className = "rPDeLR")
	private WebElement product3;
	@FindBy(css ="button[class=\"QqFHMw vslbG+ In9uk2\"]")
	private WebElement addToCart;
	@FindBy(css = "button[class=\"QqFHMw vslbG+ _3Yl67G _7Pd1Fp\"]")
	private WebElement buyNow;
	
	@FindBy(xpath = "//*[@class=\"OYP50x\"]/div[1]/div[1]/div[1]/ul/li[1]/a")
	private WebElement colour1;
	
	@FindBy(xpath = "//*[@class=\"OYP50x\"]/div[1]/div[1]/div[1]/ul/li[2]/a")
	private WebElement colour2;
	
	@FindBy (xpath = "//*[@class=\"OYP50x\"]/div[1]/div[1]/div[1]/ul/li[3]/a")
	private WebElement colour3;
	
//	Set of Action
	public void search(String search) {
		this.search.sendKeys(search,Keys.ENTER);
	}
	public void search() {
		search.sendKeys(Keys.CONTROL,"a",Keys.BACK_SPACE);
	}
	public void product() {
		try {
			product1.click();
		} catch (Exception e) {
			try {
				product2.click();
			} catch (Exception e2) {
				product3.click();
			}
			}	
	}
	public void addToCart() {
		addToCart.click();
	}
	public void buyNow() {
		buyNow.click();
	}
	
	public void colour2() {
			colour2.click();
	}
	
	
	
	
	

}
