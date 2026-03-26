package com.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameHandling {

	public static void main(String[] args) {
		
		WebDriver w = new ChromeDriver();
		w.get("https://docs.oracle.com/javase/8/docs/api/index.html?help-doc.html");
		
		w.switchTo().frame(w.findElement(By.name("packageListFrame")));
		
		w.findElement(By.linkText("java.awt.color")).click();
		
		w.switchTo().defaultContent();
		
	w.switchTo().frame(w.findElement(By.cssSelector("frame[src=\"allclasses-frame.html\"]")));
	
	w.findElement(By.linkText("ICC_ColorSpace")).click();
	
	w.switchTo().parentFrame();
		

	}

}
