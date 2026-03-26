package com.Cucumber;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class DemoLogin {
WebDriver w;
	@Given("Launch an ChromeBrowser")
	public void launch_an_chrome_browser() {
		
//        ChromeOptions options = new ChromeOptions();
//        options.addArguments("--headless");       // Run without GUI
//        options.addArguments("--no-sandbox");     // Required for Linux Jenkins
//        options.addArguments("--disable-dev-shm-usage"); // Avoid limited /dev/shm issues
//        options.addArguments("--remote-allow-origins=*"); // For ChromeDriver 111+

	    w = new ChromeDriver(/*options*/);
	}
	@Given("Navigate to praticetestautomation site.")
	public void navigate_to_praticetestautomation_site() {
	    w.get("https://practicetestautomation.com/practice-test-login/");
	}
	@When("Enter username {string} into username field.")
	public void enter_username_into_username_field(String username) {
	  w.findElement(By.id("username")).sendKeys(username);
	}
	@When("Enter password {string} into password field.")
	public void enter_password_into_password_field(String password) {
	   w.findElement(By.id("password")).sendKeys(password);
	}
	@When("Click on submit button.")
	public void click_on_submit_button() {
	   w.findElement(By.id("submit")).click();
	}
	@Then("validate {string} present in webelement.")
	public void validate_present_in_webelement(String ExpectedElement) {
	   Assert.assertEquals(w.findElement(By.cssSelector("h1[class=\"post-title\"]"))
			   .getText(), ExpectedElement);
	}
	@Then("Close the browser.")
	public void close_the_browser() {
	   w.quit();
	}
	
}
