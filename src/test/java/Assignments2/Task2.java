package Assignments2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import Basics.BaseClass;
import dev.failsafe.internal.util.Assert;

public class Task2 extends BaseClass

{
	public static WebDriver driver= null;
	@Test
	public void main() throws InterruptedException
	{
		SoftAssert soft= new SoftAssert();
		
		String expected_url="https://demowebshop.tricentis.com/";
		 driver= new ChromeDriver();
		 
		 
	    preCondition();
	     login();
	     String actual_url = driver.getCurrentUrl();
		 
		
	     
	     WebElement excellent = driver.findElement(By.id("pollanswers-1"));
	        excellent.click();
	        soft.assertTrue(excellent.isSelected());

	        // Click Good
	        WebElement good = driver.findElement(By.id("pollanswers-2"));
	        good.click();
	        soft.assertTrue(good.isSelected());

	        // Click Poor
	        WebElement poor = driver.findElement(By.id("pollanswers-3"));
	        poor.click();
	        soft.assertTrue(poor.isSelected());

	        // Click Very Bad
	        WebElement bad = driver.findElement(By.id("pollanswers-4"));
	        bad.click();
	        soft.assertTrue(bad.isSelected());
	        
	        driver.close();

	 
	
 




	
	
	
	

}
}

