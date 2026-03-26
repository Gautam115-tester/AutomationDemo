package com.HybridDrivenFramework;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Set;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import com.KeywordDrivenFramework.FlipkartRepo;
public class Flipkart {
	public static void main(String[] args) throws Exception {
		WebDriver w = new ChromeDriver();
		w.get("https://www.flipkart.com/");
		String main = w.getWindowHandle();   // first tab id capture
		FlipkartRepo repo = new FlipkartRepo(w);  // repo call
		FileInputStream fis = new FileInputStream("/home/lab-01-01/Videos/FlipkartForHDF.xlsx");
		XSSFWorkbook work = new XSSFWorkbook(fis);
		XSSFSheet sheet = work.getSheet("Sheet1");
		XSSFRow Datarow = sheet.getRow(1);
		String searchData = Datarow.getCell(0).toString();
		String search[] = searchData.split(",");
		for (String s : search) {   //  outer loop --> search data
			for(int i = 1; i <= 3;i++) {     // inner loop --> Test step
				XSSFRow testStepRow = sheet.getRow(i);
				String testStep = testStepRow.getCell(1).toString();
				switch (testStep) {
				case "Search":
					Thread.sleep(2000);
					repo.search(s);
					break;
				case "product click":
					Thread.sleep(2000);
					repo.product();
					Set<String> multi = w.getWindowHandles();
					for (String m : multi) {
						if (!m.equals(main)) {
							w.switchTo().window(m);
						}
					}
					break;
				case "Add to Cart":
					Thread.sleep(2000);
					repo.addToCart();
					Thread.sleep(2000);
					w.close();
					w.switchTo().window(main);
					Thread.sleep(2000);
					repo.search();
					break;
				default:
					System.out.println("invalid or error in step : "+testStep);
					break;
				}
			}
		}
		Thread.sleep(2000);
		w.quit();
	}
}
