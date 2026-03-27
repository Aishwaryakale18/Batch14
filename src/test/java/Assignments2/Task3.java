package Assignments2;

import static org.testng.Assert.assertTrue;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import Basics.BaseClass;

	public class Task3  extends BaseClass{
		@Test
		public void main() throws InterruptedException {
			SoftAssert soft = new SoftAssert();

		    driver.findElement(By.linkText("Gift Cards")).click();
		    driver.findElement(By.linkText("$25 Virtual Gift Card")).click();
			driver.findElement(By.className("recipient-name")).sendKeys("Suresh Kumar");
			driver.findElement(By.className("recipient-email")).sendKeys("sureshkumar@gmail.com");
			driver.findElement(By.cssSelector(".button-1.add-to-cart-button")).click();	
			driver.findElement(By.className("ico-cart")).click();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

			WebElement product = wait.until(
			    ExpectedConditions.visibilityOfElementLocated(By.xpath("//td[@class='product']"))
			);

			soft.assertTrue(product.isDisplayed(), "Gift card not added");
			
			driver.findElement(By.xpath("//input[@name='removefromcart']")).click();
			driver.findElement(By.xpath("//input[@value='Update shopping cart']")).click();
			soft.assertAll();
		}
	}
	


