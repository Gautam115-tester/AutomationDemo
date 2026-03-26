package com.KeywordDrivenFramework;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Set;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class Flipkart {
	public static void main(String[] args) throws Exception {
		WebDriver w = new ChromeDriver();
		w.get("https://www.flipkart.com/");
		FlipkartRepo repo = new FlipkartRepo(w);
		FileInputStream fis = new FileInputStream
	("/home/lab-01-01/Documents/Flipkart TestStep.xls");
		HSSFWorkbook work = new HSSFWorkbook(fis);
		HSSFSheet sheet = work.getSheet("Sheet1");
		for(int i = 1; i <= 3; i++) {
			HSSFRow	row = sheet.getRow(i);
			HSSFCell testStep = row.getCell(0);
			switch (testStep.toString()) {
			case "search product":
				Thread.sleep(2000);
				repo.search("Mobile");
				break;
			case "click on First product":
				Thread.sleep(2000);
				repo.product();
				break;
			case "Add to cart":
				String main = w.getWindowHandle();
				Set<String> multi = w.getWindowHandles();
				for(String m:multi) {
					if (!m.equals(main)) {
						w.switchTo().window(m);
						Thread.sleep(2000);
						repo.addToCart();
						Thread.sleep(2000);
						w.close();
						w.switchTo().window(main);
					}
				}
				break;
				
			default:
				System.out.println("Match not found in keyword : "+testStep.toString());
				break;
			}
			
			
		}
		
		
		

	}

}
