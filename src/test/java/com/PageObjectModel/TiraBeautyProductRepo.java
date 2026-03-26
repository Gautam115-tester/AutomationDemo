package com.PageObjectModel;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TiraBeautyProductRepo {
	public TiraBeautyProductRepo(WebDriver wd) {
		PageFactory.initElements(wd, this);
	}
//	element
	@FindBy(css = "input[placeholder=\"Search\"]")
	private WebElement search;
	@FindBy(css = "a[class=\"product-wrap\"]")
	private WebElement product;
	@FindBy(css = "button[class=\"custom-btn primary lg no-tap-highlight\"]")
	private WebElement addToBag;
	@FindBy(css = "a[class=\"wishlist-icon\"]")
	private WebElement viewCart;
// set of action
	public void search(String search) {
		this.search.sendKeys(search,Keys.ENTER);
	}
	public void search() {
		search.clear();
	}
	public void product() {
		product.click();
	}
	
	public void addToBag() {
		addToBag.click();
	}
	public void viewCart() {
		viewCart.click();
	}

}
