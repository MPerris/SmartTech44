package com.stefdef;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StefDef {

	WebDriver driver;
	
	@Given("Open browser")
	public void open_browser() {
		 driver = new ChromeDriver();
		   driver.manage().window().maximize();
	    
	}

	@And("Go to application login page")
	public void go_to_application_login_page() {
	    
		driver.get("file:///C:/Users/Owner/Documents/stag_online%20Banking%20monthly_yearly%20statement.html");
	}

	@When("Put user {string}")
	public void put_user(String User) {
	    
	    driver.findElement(By.xpath("//*[@id='username']")).sendKeys(User);
	}

	@And("Put pass {string}")
	public void put_pass(String Pass) {
	    
		 driver.findElement(By.xpath("//*[@id='password']")).sendKeys(Pass);
	}

	@And("Click login button")
	public void click_login_button() {
	    
		 driver.findElement(By.xpath("//*[@value='Login']")).click();
	    
	}

	@Then("Check login pass or failed")
	public void check_login_pass_or_failed() {
	    
		try {
			Boolean status = driver.findElement(By.xpath("//*[@id='logoutButton']")).isDisplayed();
			System.out.println("Logout button not there = " + status);
		} catch (Exception e) {
			
		}
		 
		driver.quit();
	}


	
	
	
	
	
}
