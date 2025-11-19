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


public class Parrent_login {

	WebDriver driver;

    @BeforeMethod
    public void setup() throws InterruptedException {
    	driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.poddarbrioschool.com/");
        Thread.sleep(5000);
        
    	
    }

    @Test
    public void parentloginTest() throws InterruptedException {
    	WebElement Parent_Portal = driver.findElement(By.xpath("//a[@class='top-parent-portal']"));
        Parent_Portal.click();
        Thread.sleep(2000);
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='Username']")));
        username.sendKeys("parent123");
    	Thread.sleep(1000);

    	WebElement Password = driver.findElement(By.xpath("(//input[@id='Password'])[1]"));
    	Password.sendKeys("Pass1");
    	Thread.sleep(1000);
    	
    	WebElement Login_Btn = driver.findElement(By.xpath("(//button[normalize-space()='Login'])[1]"));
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

