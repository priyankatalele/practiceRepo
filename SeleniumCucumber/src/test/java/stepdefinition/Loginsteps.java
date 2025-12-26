package stepdefinition;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.junit.Assert;

import io.cucumber.java.en.*;

public class Loginsteps {
	
	WebDriver driver;
	
	@Given("on login page")
	public void on_login_page() {
		
		driver = new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
	    
	}

	@When("User enters username {string} and password {string}")
	public void enter_valid_username_and_password(String username, String password) {
		
		driver.findElement(By.id("username")).sendKeys(username);
		driver.findElement(By.id("password")).sendKeys(password);
		
		
	    
	}

	@When("click on submit button")
	public void click_on_submit_button() {
		
		driver.findElement(By.className("btn")).click();
	    
	}

	@Then("validate the outcomes")
	public void validate_the_outcomes(String message) {
		 String actualMessage = "";
		
		try {
	        actualMessage = driver.findElement(By.id("successMsg")).getText();
	    } catch (Exception e) {
	        // Ignore, move to next
	    }

	    // Try to find error message
	    if (actualMessage.isEmpty()) {
	        try {
	            actualMessage = driver.findElement(By.id("errorMsg")).getText();
	        } catch (Exception e) {
	            // Ignore
	        }
	    }

	    // Try other possible message elements if needed
	    if (actualMessage.isEmpty()) {
	        try {
	            actualMessage = driver.findElement(By.id("warningMsg")).getText();
	        } catch (Exception e) {
	            // Ignore
	        }
	    }

		
        Assert.assertEquals("Message validation failed!", message, actualMessage);
        driver.quit();
		
		driver.findElement(By.xpath("//*[contains(text(), \"Logged In Successfully\")]"));
	   
	}

}
