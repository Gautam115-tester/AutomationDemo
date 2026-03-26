package com.PageObjectModel;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TiraBeautyProduct {
	public static void main(String[] args) throws Exception {
		WebDriver w = new ChromeDriver();
		w.get("https://www.tirabeauty.com/");
		TiraBeautyProductRepo repo = new TiraBeautyProductRepo(w);
		Thread.sleep(2000);
		repo.search("shampoo");
		Thread.sleep(2000);
		repo.product();
		
		String mainwindow = w.getWindowHandle();
		Set<String> multiwindow = w.getWindowHandles();
		
		for (String mw : multiwindow) {
			if (!mw.equals(mainwindow)) {
				w.switchTo().window(mw);
				Thread.sleep(2000);
				repo.addToBag();
				Thread.sleep(2000);
				repo.viewCart();	
			}
		}
		
		

	}

}
