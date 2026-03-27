package Basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseClass {

    public static ChromeDriver driver;

    
    public void preCondition() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demowebshop.tricentis.com");
    }

    
    public void login() throws InterruptedException {

        driver.findElement(By.className("ico-login")).click();

        driver.switchTo().activeElement()
              .sendKeys("aishwaryakale2019@gmail.com", Keys.TAB);

        driver.switchTo().activeElement()
              .sendKeys("Aishu123");

        driver.findElement(By.cssSelector("input.login-button")).click();
    }

    
    public void logout() {

        driver.findElement(By.linkText("Log out")).click();
    }

    
    public void postCondition() {
        driver.quit();
    }
}