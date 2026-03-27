package BaseClass;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

		public class Dwslogin {
			//public static ChromeDriver driver=null;
			public static WebDriver driver;
			
			@BeforeClass
		public static void preCondition() throws InterruptedException  {
			
				String browser="chrome";
				if(browser.equals("chrome"))
				{
					driver= new ChromeDriver();
				}
				else if(browser.equals("edge"))
				{
					driver= new EdgeDriver();
				}
				if(browser.equals("firefox"))
				{
					driver= new FirefoxDriver();
				}
				driver.manage().window().maximize();
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

			    driver.get(browser);
				Thread.sleep(1000);
			
		}
			
		@BeforeMethod

		public static void login() throws InterruptedException {
			driver.findElement(By.className("ico-login")).click();

			driver.switchTo().activeElement()
			      .sendKeys("aishwaryakale2019@gmail.com", Keys.TAB); 

			driver.switchTo().activeElement()// By.name("Password")).sendKeys
			      .sendKeys("Aishu123");

			driver.findElement(By.cssSelector(".button-1.login-button")).click();
			Thread.sleep(2000);
		}
		
		

		@AfterMethod
		public void logout() {

		     
		        driver.findElement(By.linkText("Log out")).click();
		    
		    

		}
		
		@AfterClass

		 
			public void postCondition() {
			     
			        driver.quit();
			    }
		
		}
			
			
			
			
		
		
		
		




	



