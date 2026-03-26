package com.DataDrivenFramework;
import java.io.FileInputStream;
import java.time.Duration;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
public class Proton_me {
	public static void main(String[] args) throws Exception {
		WebDriver w = new ChromeDriver();
		w.get("https://proton.me/mail");
		w.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		w.findElement(By.linkText("Sign in")).click();
		FileInputStream fis = new FileInputStream("/home/lab-01-01/Music/Untitled 1.xlsx");
		XSSFWorkbook work = new XSSFWorkbook(fis);
		XSSFSheet sheet = work.getSheet("proton");
		for(int i = 1; i <= 4;i++) {
			XSSFRow row = sheet.getRow(i);
			XSSFCell email = row.getCell(0);
			XSSFCell pass = row.getCell(1);
			DataFormatter dt = new DataFormatter();
			w.findElement(By.id("username")).sendKeys(email.toString());
			Thread.sleep(2000);
			w.findElement(By.id("password")).sendKeys(dt.formatCellValue(pass));
			Thread.sleep(2000);
			w.findElement(By.id("staySignedIn")).click();
			Thread.sleep(2000);
			w.findElement(By.cssSelector("button[type=\"submit\"]")).click();
			Thread.sleep(2000);
			try {
				w.findElement(By.cssSelector("button[data-testid=\"heading:userdropdown\"]")).click();
				Thread.sleep(2000);
				w.findElement(By.cssSelector("button[data-testid=\"userdropdown:button:logout\"]")).click();
				w.findElement(By.xpath("/html/body/div[4]/dialog/div/div[3]/div/button[1]")).click();
			} catch (Exception e) {
				w.findElement(By.id("username")).sendKeys(Keys.CONTROL,"a",Keys.BACK_SPACE,Keys.ENTER);
				Thread.sleep(2000);
				w.findElement(By.id("password")).sendKeys(Keys.CONTROL,"a",Keys.BACK_SPACE,Keys.ENTER);
			}
		}	
	}
}
