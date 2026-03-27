package Basics;

	import java.time.Duration;
	import java.util.List;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.Assert;
	import org.testng.annotations.AfterClass;
	import org.testng.annotations.BeforeClass;
	import org.testng.annotations.Test;

	public class OrangeHrm {

	    public static ChromeDriver  driver=null;

	    @BeforeClass
	    public void setup() {

	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	        driver.get("https://opensource-demo.orangehrmlive.com/");

	        
	        driver.findElement(By.name("username")).sendKeys("Admin");
	        driver.findElement(By.name("password")).sendKeys("admin123");
	        driver.findElement(By.xpath("//button[@type='submit']")).click();
	    }

	    @Test
	    public void verifyQuickLaunchOptions() {

	        // Locate all quick launch buttons
	        List<WebElement> options = driver.findElements(
	                By.xpath("//div[contains(@class,'orangehrm-dashboard-widget')]//button"));

	        int count = options.size();

	        System.out.println("Total Quick Launch Options: " + count);

	        // Verify 6 options
	        Assert.assertEquals(count, 6, "Quick Launch options are not 6");
	    }

	    @AfterClass
	    public void closeBrowser() {
	        driver.quit();
	    }
	}


