package com.Runner;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = "Features",
		glue = "com.Cucumber",
		tags = "@flipkart",
//		dryRun = true,
		plugin = {"html:./CucumberReport/report.html","json:./CucumberReport/report.json"}	
		)
public class CucumberRunner extends AbstractTestNGCucumberTests {

}
