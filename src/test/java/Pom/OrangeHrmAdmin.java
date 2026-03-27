package Pom;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class OrangeHrmAdmin {

    @Test
    public void main() throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        // Login
        driver.findElement(By.name("username")).sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        // Click Admin
        driver.findElement(By.xpath("//span[text()='Admin']")).click();

        // Click Add
        driver.findElement(By.xpath("//button[contains(.,'Add')]")).click();

        Actions act = new Actions(driver);

        // user role
        driver.findElement(By.xpath("(//div[@tabindex='0'])[1]")).click();
        act.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).perform();

        //  STATUS 
        driver.findElement(By.xpath("(//div[@tabindex='0'])[2]")).click();
        act.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).perform();
        
    //  EMPLOYEE NAME
        
        driver.findElement(By.xpath("//input[@placeholder='Type for hints...']")).sendKeys("John");
        Thread.sleep(2000);
        act.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).perform();

        //  USERNAME 
        String name= "Aish"+(int)(Math.random()*100);
        
        WebElement username = driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]"));
          username.sendKeys(name);
        // PASSWORD 
        driver.findElement(By.xpath("(//input[@type='password'])[1]")).sendKeys("Admin@123");

        // CONFIRM PASSWORD
        driver.findElement(By.xpath("(//input[@type='password'])[2]")).sendKeys("Admin@123");

        // SAVE
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        
        List<WebElement> users = driver.findElements(By.xpath("//div[text()='"+name+"']"));

        Assert.assertTrue(users.size() > 0);
    }
    
}