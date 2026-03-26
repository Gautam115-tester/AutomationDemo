package com.selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class Pagination {
	public static void main(String[] args) throws Exception {
		WebDriver w = new ChromeDriver();
		w.get("https://www.flipkart.com/");
		w.findElement(By.name("q")).sendKeys("iphone",Keys.ENTER);
	while (true) {
	List<WebElement> products=	w.findElements(By.className("CGtC98"));
	
	for (WebElement product : products) {
		if (product.getText().contains("Apple iPhone 12 Pro (Graphite, 512 GB)")) {
			product.click();
			return;
		}
	}
		List<WebElement> np =	w.findElements(By.className("_9QVEpD"));
		for (WebElement n : np) {
			if (n.getText().equalsIgnoreCase("next")) {
				n.click();
				Thread.sleep(2000);
				break;
			}
		}
		
	}
	}
}
