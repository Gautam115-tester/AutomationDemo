package com.PageObjectModel;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SnapDeal {
	public static void main(String[] args) throws Exception {
		WebDriver w = new ChromeDriver();
		w.get("https://www.snapdeal.com/");
		SnapDealRepo r = new SnapDealRepo(w);
		r.enterSearch("watch");
		Thread.sleep(2000);
		r.clearSearchData();
		r.selectProduct();	
	String parent =	w.getWindowHandle();
	Set<String> child = w.getWindowHandles();
	for (String c : child) {
		if (!c.equals(parent)) {
			w.switchTo().window(c);	
			r.AddToCardBtn();
		}
	}
	}
}
