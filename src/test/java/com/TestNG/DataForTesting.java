package com.TestNG;
import org.testng.annotations.DataProvider;
public class DataForTesting {
	@DataProvider
	public String[][] search() {
		                          // row column
		String[][] data = new String[3][2];
		
		data[0][0] = "Mobile";
		data[0][1] = "Mobile- Buy Products Online at Best Price in India - All Categories | Flipkart.com";
		
		data[1][0] = "Ac";
		data[1][1] = "Ac- Buy Products Online at Best Price in India - All Categories | Flipkart";
		
		data[2][0] = "Smartwatch";
		data[2][1] = "Smartwatch- Buy Products Online at Best Price in India - All Categories | Flipkart.com";
		
		return data;	
	}
	
	
}
