package tests;


import static org.testng.Assert.assertTrue;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;


public class LoginTest {

	WebDriver driver;

    @BeforeMethod
    public void setup() throws InterruptedException {
    	driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.digitalschool.com/login");
        Thread.sleep(2000);
        WebElement Login_Button = driver.findElement(By.xpath("//a[normalize-space()='Log in']"));
        Login_Button.click();
        Thread.sleep(2000);
    	
    }

    @Test
    public void studentLoginTest() throws InterruptedException {
    	WebElement User_Id = driver.findElement(By.xpath("//a[normalize-space()='Userid']"));
    	WebElement Password = driver.findElement(By.xpath("//a[normalize-space()='Password']"));
    	WebElement Login_Btn = driver.findElement(By.xpath("//a[normalize-space()='Login']"));
    	
    	User_Id.sendKeys("User1");
    	Thread.sleep(1000);
    	
    	Password.sendKeys("Pass1");
    	Thread.sleep(1000);
    	
    	Login_Btn.click();
    	Thread.sleep(1000);
    	
    	new WebDriverWait(driver, Duration.ofSeconds(20))
        .until(ExpectedConditions.urlContains("/home"));

    assertTrue(driver.getCurrentUrl().contains("/home"));
    	
    }

    @AfterMethod
    public void close () {
    	
       driver.close();
    	
    }
    }

