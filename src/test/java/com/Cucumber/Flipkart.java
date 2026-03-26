package com.Cucumber;

import static org.testng.Assert.assertEquals;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import com.KeywordDrivenFramework.FlipkartRepo;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Flipkart {
	
	WebDriver w;
	FlipkartRepo repo;
	
	@Given("User launch an Chrome Browser")
	public void user_launch_an_chrome_browser() {
	     w =  new ChromeDriver();
	     repo = new FlipkartRepo(w);
	     
	}

	@Given("User Navigate to the Flipkart.com")
	public void user_navigate_to_the_flipkart_com() {
	    w.get("https://www.flipkart.com/");
	}

	@Given("User Search {string} as a product.")
	public void user_search_as_a_product(String string) {
	  repo.search(string);
	  
	}

	@Given("Select first {string} as a product.")
	public void select_first_as_a_product(String string) {
		repo.product();
		String main = w.getWindowHandle();
		Set<String> multi = w.getWindowHandles();
		for (String m : multi) {
			if (!m.equals(main)) {
				w.switchTo().window(m);
			}
		}
	}

	@When("Click on Add to cart button.")
	public void click_on_add_to_cart_button() {
	    repo.addToCart();
	}

	@Then("After Click on Add to card user should be directed to ViewCart page And Validate user has been redirected to the viewpage by using page title.")
	public void after_click_on_add_to_card_user_should_be_directed_to_view_cart_page_and_validate_user_has_been_redirected_to_the_viewpage_by_using_page_title() throws Exception {
		Thread.sleep(1000);
		assertEquals(w.getTitle(), "Shopping Cart | Flipkart.com");
		
		w.quit();
		
	}
	
	
	@When("Click on BuyNow button.")
	public void click_on_buy_now_button() {
	   repo.buyNow();
	}
	@Then("After Click on BUYNOW user should be directed to BUYNOW page And Validate user has been redirected to the BUYNOW by using page title.")
	public void after_click_on_buynow_user_should_be_directed_to_buynow_page_and_validate_user_has_been_redirected_to_the_buynow_by_using_page_title() throws Exception {
		Thread.sleep(1000);
	    Assert.assertEquals(w.getTitle(), "Flipkart.com: Secure Payment: Login > Select Shipping Address > Review Order > Place Order");
	    w.quit();
	}

}
