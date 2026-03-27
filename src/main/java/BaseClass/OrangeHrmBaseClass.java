package BaseClass;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.*;

public class OrangeHrmBaseClass {

    public static WebDriver driver;
    public Properties prop;
    @BeforeSuite
    public void loadProperties() throws IOException {
        prop = new Properties();
        FileInputStream file = new FileInputStream("src\\test\\resources\\loginCredentialsHrm.properties");
        prop.load(file);
    }

    @BeforeClass
    public void preCondition() {

        String browser = prop.getProperty("browser");

        if (browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        }
        else if (browser.equals("firefox")) {
			driver = new FirefoxDriver();
		}
		else if (browser.equals("edge")) {
			driver = new EdgeDriver();
		}

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get(prop.getProperty("url"));
    }

    @BeforeMethod
    public void login() {

        driver.findElement(By.name("username")).sendKeys(prop.getProperty("username"));
        driver.findElement(By.name("password")).sendKeys(prop.getProperty("password"));
        driver.findElement(By.xpath("//button[@type='submit']")).click();
    }

    @AfterMethod
    public void logout() throws InterruptedException {
        Thread.sleep(2000); // demo purpose
        driver.findElement(By.xpath("//span[@class='oxd-userdropdown-tab']")).click();
        driver.findElement(By.xpath("//a[text()='Logout']")).click();
    }

    @AfterClass
    public void postCondition() {
        driver.quit();
    }
}