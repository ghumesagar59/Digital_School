package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.*;

import utils.DriverFactory;

public class Quicklinks {

	
	WebDriver driver = DriverFactory.getDriver();

    @BeforeMethod
    public void setup() throws InterruptedException {

        driver.get("https://www.poddarbrioschool.com/");
        Thread.sleep(5000);
        
    	

    }

    @Test
    public void Click_Quicklinks() throws InterruptedException {
    	
    	WebElement About_us = driver.findElement(By.xpath("(//li[@class='footer-orange-text'][normalize-space()='About Us'])[2]"));
    	JavascriptExecutor js = (JavascriptExecutor) driver;
    	js.executeScript("arguments[0].click();", About_us);
    	Thread.sleep(2000);
    	driver.navigate().back();
    	
    	WebElement Careers = driver.findElement(By.xpath("(//li[contains(text(),'Careers')])[2]"));
    	JavascriptExecutor js2 = (JavascriptExecutor) driver;
    	js2.executeScript("arguments[0].click();", Careers);
    	Thread.sleep(2000);
    	driver.navigate().back();
    	
    	WebElement Academics = driver.findElement(By.xpath("(//li[@class='footer-orange-text'][normalize-space()='Academics'])[2]"));
    	JavascriptExecutor js3 = (JavascriptExecutor) driver;
    	js3.executeScript("arguments[0].click();", Academics);
    	Thread.sleep(2000);
    	driver.navigate().back();
    	
    	WebElement Activities = driver.findElement(By.xpath("(//li[contains(text(),'Activities')])[2]"));
    	JavascriptExecutor js4 = (JavascriptExecutor) driver;
    	js4.executeScript("arguments[0].click();", Activities);
    	Thread.sleep(2000);
    	driver.navigate().back();

    	WebElement Events = driver.findElement(By.xpath("(//li[contains(text(),'Events')])[2]"));
    	JavascriptExecutor js5 = (JavascriptExecutor) driver;
    	js5.executeScript("arguments[0].click();", Events);
    	Thread.sleep(2000);
    	driver.navigate().back();

    	WebElement Contact_Us = driver.findElement(By.xpath("(//li[contains(text(),'Contact Us')])[2]"));
    	JavascriptExecutor js7 = (JavascriptExecutor) driver;
    	js7.executeScript("arguments[0].click();", Contact_Us);
    	Thread.sleep(2000);
    	driver.navigate().back();

    	WebElement Facilities = driver.findElement(By.xpath("(//li[@class='footer-orange-text'][normalize-space()='Facilities'])[2]"));
    	JavascriptExecutor js8 = (JavascriptExecutor) driver;
    	js8.executeScript("arguments[0].click();", Facilities);
    	Thread.sleep(2000);
    	driver.navigate().back();

    	WebElement Online_admission = driver.findElement(By.xpath("(//li[contains(text(),'Online Admissions')])[2]"));
    	JavascriptExecutor js1 = (JavascriptExecutor) driver;
    	js1.executeScript("arguments[0].click();", Online_admission);
    	Thread.sleep(2000);
    	
    	WebElement Results = driver.findElement(By.xpath("(//li[contains(text(),'Results')])[2]"));
    	JavascriptExecutor js6 = (JavascriptExecutor) driver;
    	js6.executeScript("arguments[0].click();", Results);
    	Thread.sleep(2000);
    	
    	
    }

    @AfterMethod
    public void quite () {
    	
       driver.quit();
    	
    }
    }

