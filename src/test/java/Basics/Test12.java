package Basics;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class Test12 extends BaseClass {
	@Test

    public void Test12() throws InterruptedException {

        preCondition();
        login();

        // Scroll Down
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,1500)");

        // Click social links
        driver.findElement(By.xpath("//a[text()='Facebook']")).click();
        driver.findElement(By.xpath("//a[text()='Twitter']")).click();
        driver.findElement(By.xpath("//a[text()='YouTube']")).click();
        driver.findElement(By.xpath("//a[text()='Google+']")).click();

        // Get all window handles
        Set<String> handles = driver.getWindowHandles();

        for(String h : handles)
        {
            driver.switchTo().window(h);

            String url = driver.getCurrentUrl();

            // Only Facebook actions
            if(url.contains("facebook"))
            {
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));

                // Click Create New Account
                By.xpath("//a[contains(@data-testid,'open-registration-form-button')]");

                // Fill details
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("firstname")));

                driver.findElement(By.name("firstname")).sendKeys("Aishwarya");
                driver.findElement(By.name("lastname")).sendKeys("Kale");
                driver.findElement(By.name("reg_email__")).sendKeys("9876543210");
                driver.findElement(By.name("reg_passwd__")).sendKeys("Password@123");

                driver.findElement(By.id("day")).sendKeys("18");
                driver.findElement(By.id("month")).sendKeys("Jul");
                driver.findElement(By.id("year")).sendKeys("2002");

                driver.findElement(By.xpath("//input[@value='1']")).click();
            }

            // For Twitter, YouTube, Google → do nothing
        }

        logout();
        Thread.sleep(2000);
        postCondition();
    }
}