package Basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;


public class TestCase11 extends BaseClass {
	@Test
	 public void Test1() throws InterruptedException
	 {
		 
		 preCondition();
		 
		 login();
		
	        // Scroll Down
	        JavascriptExecutor js = (JavascriptExecutor) driver;
	        js.executeScript("window.scrollBy(0,500)");

	        // Click 25$ Gift Card
	        driver.findElement(By.linkText("$25 Virtual Gift Card")).click();

	        // Fill gift card details
	        driver.findElement(By.id("giftcard_2_RecipientName")).sendKeys("john");
	        driver.findElement(By.id("giftcard_2_RecipientEmail")).sendKeys("john@gmail.com");
	        
	        driver.findElement(By.id("giftcard_2_Message")).sendKeys("Happy Birthday");

	        // Change quantity to 2
	        driver.findElement(By.id("addtocart_2_EnteredQuantity")).clear();
	        driver.findElement(By.id("addtocart_2_EnteredQuantity")).sendKeys("2");

	        // Add to cart
	        driver.findElement(By.id("add-to-cart-button-2")).click();
	     // Verify product added to cart
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("bar-notification")));

	        String message = driver.findElement(By.className("content")).getText();

	        if(message.contains("The product has been added"))
	        {
	            System.out.println("Gift card added successfully");
	        }

	        Thread.sleep(4000);

	        
		 logout();
		 Thread.sleep(2000);
		 postCondition();
	 }

}
