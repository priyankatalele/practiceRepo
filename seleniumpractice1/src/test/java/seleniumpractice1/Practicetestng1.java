package seleniumpractice1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class Practicetestng1 {
	WebDriver driver;
	
	@BeforeClass
	void setup()
	{
		driver= new ChromeDriver();
		driver.get("https://courses.ultimateqa.com/users/sign_in");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	@BeforeMethod
	void login()
	{
		driver.findElement(By.xpath("//input[@id='user[email]']")).sendKeys("test.test21195@gmail.com");
		driver.findElement(By.xpath("//input[@id='user[password]']")).sendKeys("Priyanka");
		driver.findElement(By.cssSelector(".button.button-primary")).click();
	}
	
	@Test
	void daashboaard()
	{
		String text1 = driver.findElement(By.cssSelector(".dropdown__toggle-button")).getText();
		Assert.assertEquals(text1, "Priyanka T");
	}
	
	@AfterMethod
	void logout()
	{
		//logout will be ATER
	}
	
	@AfterClass
	void tear()
	{
		driver.close();
	}
	

}
