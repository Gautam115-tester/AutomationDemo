package com.PageObjectModel;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
public class SnapDealRepo {
	WebDriver w;
	public SnapDealRepo(WebDriver wd) {
		w = wd;
	}
//	element 
	private By search = By.id("inputValEnter");
	private By product = By.cssSelector
			("a[class=\"dp-widget-link noUdLine hashAdded\"]");
	private By AddToCard = By.id("add-cart-button-id");
//	Set of Actions 
	public void enterSearch(String searchData) {
		w.findElement(search).sendKeys(searchData,Keys.ENTER);
	}
	public void clearSearchData() {
		w.findElement(search).clear();
	}
	public void selectProduct() {
		w.findElement(product).click();
	}
	public void AddToCardBtn() {
		w.findElement(AddToCard).click();
	}
}