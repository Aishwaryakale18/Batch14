package TestNgFeatures;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import BaseClass.Dwslogin;


public class TestCase1  extends Dwslogin{
	@Test
	public void tc_001() throws InterruptedException{
		
		
		 driver.findElement(By.xpath("//a[contains(text(),'Digital downloads')]")).click();
		 System.out.println("tc_001");
		
	}
	@Test
	public void tc_002() throws InterruptedException{
		System.out.println("tc_002");
	
	}
	public void tc_003() throws InterruptedException{
		System.out.println("tc_003");
	
	}
	

}
