package seleniumpractice1;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class interview {

	public static void main(String[] args) {
		//launching chrome browser
		WebDriver driver = new ChromeDriver();
		//for maximizing browser window
		driver.manage().window().maximize();
		//global implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigation to url
		driver.get("https://www.flipkart.com/");
		
		//clicking on mobiles and tablet menu option
		driver.findElement(By.xpath("//a[@aria-label = 'Mobiles & Tablets']")).click();
		//verify the page title
		String expectedTitle = "Mobile Phones Online at Best Prices in India";
	    String actualTitle = driver.getTitle();
	    Assert.assertEquals(actualTitle, expectedTitle, "Page title verification failed!");
	    //hover over baby and kids menu option
	  Actions action = new Actions(driver);
		WebElement hover1 = driver.findElement(By.xpath("//span[@class = 'TSD49J'][5]"));
		action.moveToElement(hover1).perform();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		//clicking on puzzles submenu
		driver.findElement(By.xpath("//a[@title = 'Puzzles']")).click();
		
		wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[contains(text(), 'Brand')]")));

		// Scroll and click "Play Panda" checkbox
		try {
		    WebElement brand = driver.findElement(By.xpath("//label[contains(., 'PLAY PANDA')]"));
		   
		    wait.until(ExpectedConditions.elementToBeClickable(brand)).click();
		    System.out.println("Clicked Play Panda brand filter.");
		} catch (Exception e) {
		    System.out.println("Failed to click Play Panda: " + e.getMessage());
		}

		 //sorting by newest first      
		By newestFirstLocator = By.xpath("//div[@class='zg-M3Z _0H7xSG']");

		try {
		    wait.until(ExpectedConditions.elementToBeClickable(newestFirstLocator)).click();
		} catch (Exception e) {
		    WebElement fallback = driver.findElement(newestFirstLocator);
		    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", fallback);
		}
                 
          //clicking on first product after sorting       
         List<WebElement> products = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
                 By.xpath("//div[@class='_75nlfW']")));
             if (!products.isEmpty()) {
                 WebElement firstProduct = products.get(0);
                 WebElement productLink = firstProduct.findElement(By.xpath(".//a[contains(@href, 'play-panda')]"));

                 String expectedProductUrl = productLink.getAttribute("href");
                 productLink.click();

                 // Switch to new tab
                 for (String handle : driver.getWindowHandles()) {
                     driver.switchTo().window(handle);
                 }

                 // Validate product page
                 String actualUrl = driver.getCurrentUrl();
                 if (actualUrl.contains("play-panda")) {
                     System.out.println("Product page loaded correctly: " + expectedProductUrl);
                 } else {
                     System.out.println("Unexpected product page: " + expectedProductUrl);
                 }
             } else {
                 System.out.println("No products found after sorting.");
             }

             driver.quit();
         



		
		
				
		

	}

}
