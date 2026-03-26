package com.DataDrivenFramework;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Set;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
public class Flipkart {
	public static void main(String[] args) throws Exception {
		WebDriver w = new ChromeDriver();
		w.get("https://www.flipkart.com/");
		FileInputStream fis = new FileInputStream("/home/lab-01-01/Music/FlipkartProduct.xlsx");
		XSSFWorkbook work = new XSSFWorkbook(fis);
		XSSFSheet sheet = work.getSheet("Sheet1");
		for(int i = 1; i <=5;i++) {
			XSSFRow row = sheet.getRow(i);
			XSSFCell product = row.getCell(0);
			w.findElement(By.name("q")).sendKeys(product.toString(),Keys.ENTER);
			w.navigate().refresh();
			try {
				Thread.sleep(5000);
				w.findElement(By.className("CGtC98")).click();
			} catch (Exception e) {
				Thread.sleep(5000);
				w.findElement(By.className("wjcEIp")).click();
			}
			String parent  = w.getWindowHandle();
			Set<String> child = w.getWindowHandles();
			for (String c : child) {
				if (!c.equalsIgnoreCase(parent)) {
					w.switchTo().window(c);
					w.navigate().refresh();
					WebElement addtocart = w.findElement(By.cssSelector("button[class=\"QqFHMw vslbG+ In9uk2\"]"));
					Actions act = new Actions(w);
					act.moveToElement(addtocart).click().perform();
					Thread.sleep(5000);
					w.close();
					w.switchTo().window(parent);
				}
			}
			w.findElement(By.name("q")).sendKeys(Keys.CONTROL,"a",Keys.BACK_SPACE);
//			Thread.sleep(2000);
//			w.findElement(By.name("q")).sendKeys(Keys.BACK_SPACE);
		}
	}
}
