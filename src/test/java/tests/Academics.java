package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class Academics {

	WebDriver driver;

    @BeforeMethod
    public void setup() throws InterruptedException {
    	driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.poddarbrioschool.com/");
        Thread.sleep(2000);
       
    }

    @Test
    public void Click_Academics() throws InterruptedException {
    	
    	WebElement Pre_Primary = driver.findElement(By.xpath("(//a[normalize-space()='Pre-Primary'])[1]"));
    	JavascriptExecutor js = (JavascriptExecutor) driver;
    	js.executeScript("arguments[0].click();", Pre_Primary);
    	Thread.sleep(2000);
    	driver.navigate().back();
    	
    	WebElement I_to_V = driver.findElement(By.xpath("(//a[normalize-space()='Primary I to V'])[1]"));
    	JavascriptExecutor js1 = (JavascriptExecutor) driver;
    	js1.executeScript("arguments[0].click();", I_to_V);
    	Thread.sleep(2000);
    	driver.navigate().back();
    	
    	WebElement VI_to_X = driver.findElement(By.xpath("(//a[normalize-space()='Secondary (VI to X)'])[1]"));
    	JavascriptExecutor js2 = (JavascriptExecutor) driver;
    	js2.executeScript("arguments[0].click();", VI_to_X);
    	Thread.sleep(2000);
    	driver.navigate().back();
    	
    	WebElement Senior_Secondary = driver.findElement(By.xpath("(//a[contains(text(),'Senior Secondary CBSE 11 to 12')])[1]"));
    	JavascriptExecutor js3 = (JavascriptExecutor) driver;
    	js3.executeScript("arguments[0].click();", Senior_Secondary);
    	Thread.sleep(2000);
    	driver.navigate().back();
    	
    	WebElement Psychology = driver.findElement(By.xpath("(//a[normalize-space()='Psychology & Counselling'])[1]"));
    	JavascriptExecutor js4 = (JavascriptExecutor) driver;
    	js4.executeScript("arguments[0].click();", Psychology);
    	Thread.sleep(2000);
    	driver.navigate().back();

    	WebElement Annual_Report = driver.findElement(By.xpath("(//a[contains(text(),'Annual Report 2022-23')])[1]"));
    	JavascriptExecutor js5 = (JavascriptExecutor) driver;
    	js5.executeScript("arguments[0].click();", Annual_Report);
    	Thread.sleep(2000);
    	driver.navigate().back();

    	WebElement Teacher_Training = driver.findElement(By.xpath("(//a[contains(text(),'Teacher Training')])[1]"));
    	JavascriptExecutor js6 = (JavascriptExecutor) driver;
    	js6.executeScript("arguments[0].click();", Teacher_Training);
    	Thread.sleep(2000);
    	driver.navigate().back();
    	
    	
    }

    @AfterMethod
    public void close () {
    	
       driver.close();
    	
    }
    }

