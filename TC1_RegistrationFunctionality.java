package PracticeTestNG.ExpandTesting;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TC1_RegistrationFunctionality {

	WebDriver driver;	
	@BeforeClass()
	void beforetest()
	{
		
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));				
		driver.get("https://practice.expandtesting.com/register");
		driver.manage().window().maximize();
	}
	
	@Test(priority=1,groups={"sanity","functional"})
	void validusername()
	{
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys("bhaiji1");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Goluvits@007");
		driver.findElement(By.xpath("//input[@id='confirmPassword']")).sendKeys("Goluvits@007");
		WebElement click =driver.findElement(By.xpath("//button[normalize-space()='Register']"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", click);
		driver.findElement(By.xpath("//li[@class='breadcrumb-item active']")).isDisplayed();
		//Assert.assertTrue(driver.getCurrentUrl().contains("Login Page"));
		WebElement successmessage=driver.findElement(By.xpath("//b[normalize-space()='Successfully registered, you can log in now.']"));
		Assert.assertEquals(successmessage.getText(), "Successfully registered, you can log in now.");
	
			
		}
	
	@Test(priority=2,groups={"sanity","functional"})
	void blankusername() throws InterruptedException
	{
		Thread.sleep(2000);
		WebElement register=driver.findElement(By.xpath("//a[normalize-space()='here']"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", register);
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys("");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Goluvits@007");
		driver.findElement(By.xpath("//input[@id='confirmPassword']")).sendKeys("Goluvits@007");
		WebElement click =driver.findElement(By.xpath("//button[normalize-space()='Register']"));
		js.executeScript("arguments[0].click();", click);
		Thread.sleep(2000);
		WebElement errormessage1=driver.findElement(By.xpath("//b[normalize-space()='All fields are required.']"));
		Assert.assertEquals(errormessage1.getText(), "All fields are required.");
	}
@Test(priority=3,groups={"sanity","functional"})	
void blankpassword() throws InterruptedException
{
	driver.findElement(By.xpath("//input[@id='username']")).sendKeys("vinay1");
	driver.findElement(By.xpath("//input[@id='password']")).sendKeys("");
	driver.findElement(By.xpath("//input[@id='confirmPassword']")).sendKeys("Goluvits@007");
	WebElement click =driver.findElement(By.xpath("//button[normalize-space()='Register']"));
	JavascriptExecutor js = (JavascriptExecutor) driver;
	js.executeScript("arguments[0].click();", click);
	Thread.sleep(2000);
	WebElement errormessage2=driver.findElement(By.xpath("//b[normalize-space()='All fields are required.']"));
	Assert.assertEquals(errormessage2.getText(), "All fields are required.");
}

@Test(priority=4,groups="sanity")
void nonmatchingpassword() throws InterruptedException
{
	driver.findElement(By.xpath("//input[@id='username']")).sendKeys("vinay1");
	driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Goluvits@007");
	driver.findElement(By.xpath("//input[@id='confirmPassword']")).sendKeys("Abcd@007");
	WebElement click =driver.findElement(By.xpath("//button[normalize-space()='Register']"));
	JavascriptExecutor js = (JavascriptExecutor) driver;
	js.executeScript("arguments[0].click();", click);
	Thread.sleep(2000);
	WebElement errormessage3=driver.findElement(By.xpath("//div[@id='flash']"));
	Assert.assertEquals(errormessage3.getText(), "Passwords do not match.");
}

@AfterClass
void browserquit()
{
	driver.close();
}
	
	
	
	
	
		
	}
	
		

