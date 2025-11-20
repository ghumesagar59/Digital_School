package tests;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;


public class Admission {

	WebDriver driver;

    @BeforeMethod
    public void setup() throws InterruptedException {
    	driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.poddarbrioschool.com/");
        Thread.sleep(2000);
        WebElement Apply = driver.findElement(By.xpath("//div[@class='item banner-two']//a[@class='yellow-button blue-common-btn'][normalize-space()='Apply Now']"));
        Apply.click();
        Thread.sleep(10000);
    	
    }

    @Test
    public void studentAdmissionTest() throws InterruptedException {
    	
    	//Academic Details
    	
    	WebElement academicYear = driver.findElement(By.xpath("(//select[@id='ddl12AcademicYearId'])[1]"));
    	WebElement parentMobileNo = driver.findElement(By.xpath("(//input[@id='txtmobileno'])[1]"));
    	WebElement studentDOB = driver.findElement(By.xpath("(//input[@id='DOB'])[1]"));
    	WebElement grade = driver.findElement(By.xpath("(//select[@id='Classes'])[1]"));
    	WebElement get = driver.findElement(By.xpath("(//button[normalize-space()='Get'])[1]"));

    	//Student Details
    	
    	WebElement firstName = driver.findElement(By.xpath("//label[normalize-space()='First Name']"));
    	WebElement middleName = driver.findElement(By.xpath("//label[normalize-space()='Middle Name']"));
    	WebElement surName = driver.findElement(By.xpath("//label[normalize-space()='Sur Name']"));
    	WebElement gender = driver.findElement(By.xpath("//label[normalize-space()='Gender']"));
    	WebElement presentGrade = driver.findElement(By.xpath("//label[normalize-space()='Present Grade']"));
    	WebElement currentSchoolLocation = driver.findElement(By.xpath("//label[normalize-space()='Current School Location']"));
    	WebElement availabilityOfPC = driver.findElement(By.xpath("//label[contains(normalize-space(), 'Availability of Personal Computer')]"));
    	WebElement nameOfCurrentSchool = driver.findElement(By.xpath("//label[normalize-space()='Name Of Current School']"));
    	WebElement internetConnected = driver.findElement(By.xpath("//label[contains(normalize-space(), 'Internet connected to Personal Computer')]"));
    	WebElement relationWithStudent = driver.findElement(By.xpath("//label[contains(normalize-space(), 'Relation with student')]"));
    	WebElement parentalStatus = driver.findElement(By.xpath("//label[normalize-space()='Parental status']"));
    	WebElement childCustodian = driver.findElement(By.xpath("//label[normalize-space()='Child Custodian']"));

    	//Father’s Details

    	WebElement fatherName = driver.findElement(By.xpath("//label[normalize-space()='Father Name']"));
    	WebElement fatherMobileNo = driver.findElement(By.xpath("//label[normalize-space()='Father Mobile No']"));
    	WebElement fatherEmail = driver.findElement(By.xpath("//label[normalize-space()='Father Email']"));
    	WebElement fatherOccupation = driver.findElement(By.xpath("//label[normalize-space()='Father Occupation']"));
    	WebElement fatherQualification = driver.findElement(By.xpath("//label[normalize-space()='Father Qualification']"));
    	WebElement fatherDesignation = driver.findElement(By.xpath("//label[normalize-space()='Father Designation']"));

    	//Mother’s Details

    	WebElement motherName = driver.findElement(By.xpath("//label[normalize-space()='Mother Name']"));
    	WebElement motherEmail = driver.findElement(By.xpath("//label[normalize-space()='Mother Email']"));
    	WebElement motherMobile = driver.findElement(By.xpath("//label[normalize-space()='Mother Mobile']"));
    	WebElement motherOccupation = driver.findElement(By.xpath("//label[normalize-space()='Mother Occupation']"));
    	WebElement motherQualification = driver.findElement(By.xpath("//label[normalize-space()='Mother Qualification']"));
    	WebElement motherDesignation = driver.findElement(By.xpath("//label[normalize-space()='Mother Designation']"));

    	//Address Details

    	WebElement streetAddress = driver.findElement(By.xpath("//label[normalize-space()='Street Address']"));
    	WebElement houseNo = driver.findElement(By.xpath("//label[normalize-space()='house no']"));
    	WebElement zipcode = driver.findElement(By.xpath("//label[normalize-space()='Zipcode']"));
    	WebElement country = driver.findElement(By.xpath("//label[normalize-space()='Country']"));
    	WebElement state = driver.findElement(By.xpath("//label[normalize-space()='State']"));
    	WebElement city = driver.findElement(By.xpath("//label[normalize-space()='City']"));
    	WebElement declarationCheckbox = driver.findElement(By.xpath("//input[@type='checkbox']"));
    	WebElement submitBtn = driver.findElement(By.xpath("//button[normalize-space()='Submit']"));

    	//Academic Details

    	academicYear.sendKeys("2025-2026");
    	Thread.sleep(500);

    	parentMobileNo.sendKeys("9284340700");
    	Thread.sleep(500);

    	studentDOB.sendKeys("10/05/2015");
    	Thread.sleep(500);

    	grade.sendKeys("5");
    	Thread.sleep(500);
    	
    	get.click();
    	Thread.sleep(5000);

    	//Student Details

    	firstName.sendKeys("Aarav");
    	Thread.sleep(500);

    	middleName.sendKeys("Ramesh");
    	Thread.sleep(500);

    	surName.sendKeys("Sharma");
    	Thread.sleep(500);

    	gender.sendKeys("Male");
    	Thread.sleep(500);

    	presentGrade.sendKeys("4");
    	Thread.sleep(500);

    	currentSchoolLocation.sendKeys("Chhatrapati Sambhajinagar");
    	Thread.sleep(500);

    	availabilityOfPC.sendKeys("Yes");
    	Thread.sleep(500);

    	nameOfCurrentSchool.sendKeys("Jain International School");
    	Thread.sleep(500);

    	internetConnected.sendKeys("Yes");
    	Thread.sleep(500);

    	relationWithStudent.sendKeys("Father");
    	Thread.sleep(500);

    	parentalStatus.sendKeys("Married");
    	Thread.sleep(500);

    	childCustodian.sendKeys("Both Parents");
    	Thread.sleep(500);

    	//Father's Details

    	fatherName.sendKeys("Ramesh Sharma");
    	Thread.sleep(500);

    	fatherMobileNo.sendKeys("9284340700");
    	Thread.sleep(500);

    	fatherEmail.sendKeys("rameshsharma@gmail.com");
    	Thread.sleep(500);

    	fatherOccupation.sendKeys("Engineer");
    	Thread.sleep(500);

    	fatherQualification.sendKeys("B.Tech");
    	Thread.sleep(500);

    	fatherDesignation.sendKeys("Application Engineer");
    	Thread.sleep(500);

    	//Mother's Details

    	motherName.sendKeys("Sita Sharma");
    	Thread.sleep(500);

    	motherEmail.sendKeys("sitasharma@gmail.com");
    	Thread.sleep(500);

    	motherMobile.sendKeys("9284340701");
    	Thread.sleep(500);

    	motherOccupation.sendKeys("House Wife");
    	Thread.sleep(500);

    	motherQualification.sendKeys("B.Sc");
    	Thread.sleep(500);

    	motherDesignation.sendKeys("Null");
    	Thread.sleep(500);

    	//Address Details

    	streetAddress.sendKeys("121 Sara Samruddhi");
    	Thread.sleep(500);

    	houseNo.sendKeys("Row House 121");
    	Thread.sleep(500);

    	zipcode.sendKeys("423703");
    	Thread.sleep(500);

    	country.sendKeys("India");
    	Thread.sleep(500);

    	state.sendKeys("Maharashtra");
    	Thread.sleep(500);

    	city.sendKeys("Rotegaon");
    	Thread.sleep(500);
    	
    	declarationCheckbox.click();
    	Thread.sleep(500);
    	
    	submitBtn.click();
    	Thread.sleep(500);
    	
    	
    }

    @AfterMethod
    public void close () {
    	
       driver.close();
    	
    }
    }

