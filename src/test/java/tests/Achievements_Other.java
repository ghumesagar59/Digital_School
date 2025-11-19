package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.*;
import utils.DriverFactory;


public class Achievements_Other {

	WebDriver driver = DriverFactory.getDriver();

    @BeforeMethod
    public void setup() throws InterruptedException {
    	
        driver.get("https://www.poddarbrioschool.com/");
        Thread.sleep(5000);
        
    	
    }

    @Test
    public void achievements_other() throws InterruptedException {
    	
    	WebElement achievements = driver.findElement(By.xpath("//span[@class='green-text']"));
    	JavascriptExecutor js = (JavascriptExecutor) driver;
    	js.executeScript("arguments[0].click();", achievements);
    	Thread.sleep(2000);
    	
    	WebElement career = driver.findElement(By.xpath("//span[normalize-space()='Career']"));
    	JavascriptExecutor js1 = (JavascriptExecutor) driver;
    	js1.executeScript("arguments[0].click();", career);
    	Thread.sleep(2000);
    	
    	WebElement online_admission = driver.findElement(By.xpath("//span[normalize-space()='Online Admissions']"));
    	JavascriptExecutor js2 = (JavascriptExecutor) driver;
    	js2.executeScript("arguments[0].click();", online_admission);
    	Thread.sleep(2000);
    	
    	WebElement About_Us = driver.findElement(By.xpath("(//a[normalize-space()='About Us'])[1]"));
    	JavascriptExecutor js3 = (JavascriptExecutor) driver;
    	js3.executeScript("arguments[0].click();", About_Us);
    	Thread.sleep(2000);
    	
    	WebElement Our_Facilities = driver.findElement(By.xpath("(//a[normalize-space()='Our Facilities'])[1]"));
    	JavascriptExecutor js4 = (JavascriptExecutor) driver;
    	js4.executeScript("arguments[0].click();", Our_Facilities);
    	Thread.sleep(2000);
    	
    }

    @AfterMethod
    public void close () {
    	
       driver.close();
    	
    }
    }

