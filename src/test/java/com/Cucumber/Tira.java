package com.Cucumber;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import com.PageObjectModel.TiraBeautyProductRepo;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Tira {
WebDriver w;
TiraBeautyProductRepo repo;
	@Given("launch chrome browser.")
	public void launch_chrome_browser() {
	   w = new ChromeDriver();
	  repo  = new TiraBeautyProductRepo(w);
	}

	@Given("Navigate to tirabeauty.com site.")
	public void navigate_to_tirabeauty_com_site() {
	   w.get("https://www.tirabeauty.com/");
	}

	@When("Search {string} as a product in Search element.")
	public void search_as_a_product_in_search_element(String product) {
	   repo.search(product);
	}

	@Then("Verify page title {string} vs Actual url.")
	public void verify_page_title_vs_actual_url(String ExpectedURL) throws Exception {
	    Thread.sleep(2000);
	    Assert.assertEquals(w.getCurrentUrl(), ExpectedURL);
	}
}
