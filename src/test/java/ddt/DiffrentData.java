package ddt;

import org.openqa.selenium.By;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Basics.BaseClass;

public class DiffrentData extends BaseClass{
		@DataProvider(name = "dws")
		public Object[][] sender(){
			
			Object[][] obj = new Object[3][2];
			obj[0][0] = "aishwaryakale2019@gmail.com";
			obj[0][1] = "Aishu18@911";
			obj[1][0] = "aishu1234@gmail.com";
			obj[1][1] = "Aish12345@911";
			obj[2][0] = "aishukale142@gmail.com";
			obj[2][1] = "Aish234@911";
			return obj;
		}
		@Test(dataProvider = "dws")
		public void reciever(String username,String password) throws InterruptedException {
			preCondition();
			Thread.sleep(2000);
			driver.findElement(By.className("ico-login")).click();
			driver.findElement(By.id("Email")).sendKeys(username);
			driver.findElement(By.name("Password")).sendKeys(password);
			driver.findElement(By.cssSelector(".button-1.login-button")).click();
			Thread.sleep(3000);
			postCondition();
		}
	}


