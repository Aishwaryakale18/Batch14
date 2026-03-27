package Listeners;

import static org.testng.Assert.fail;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import BaseClass.Dwslogin;

@Listeners(com.crm.Listeners.TakeScreenshot2.class )
public class Dashboard2 extends Dwslogin{
	@Test(priority=0)
	public void csk() {
		
		
		driver.get("https://www.chennaisuperkings.com/");
		driver.close();
		System.out.println("I am main 1");
		
		

}
	@Test(priority=1)
	public void rcb()
	{
        driver.get("https://www.royalchallengers.com/");
		driver.close();
		System.out.println("I am main 2");
		fail();
		

}
	@Test(priority=2,dependsOnMethods="rcb")
	public void mi()
	{
		driver.get("https://www.mumbaiindians.com/");
		driver.close();
		System.out.println("I am main 3");
		
		

}
	
}

	



