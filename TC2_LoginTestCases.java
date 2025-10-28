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
import org.testng.annotations.Test;

public class TC2_LoginTestCases {

	WebDriver driver;
	@BeforeClass()
	void beforetest()
	{
		driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://practice.expandtesting.com/login");
		driver.manage().window().maximize();
	}
	
	@Test(priority=1,groups={"regression","funtional"})
	void validlogin() throws InterruptedException
	{
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys("practice");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("SuperSecretPassword!");
		Thread.sleep(2000);
		WebElement loginbtn =driver.findElement(By.xpath("//button[@id='submit-login']"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", loginbtn);
		Thread.sleep(2000);
		Assert.assertTrue(driver.getCurrentUrl().contains("/secure"));
		
		WebElement successmsg=driver.findElement(By.xpath("//b[normalize-space()='You logged into a secure area!']"));
		Assert.assertEquals(successmsg.getText(), "You logged into a secure area!");
		
		WebElement logoutbtn=driver.findElement(By.xpath("//i[@class='icon-2x icon-signout']"));
		Assert.assertTrue(logoutbtn.isDisplayed(),"Logout Button is not displayed");
		js.executeScript("arguments[0].click();", logoutbtn);	
		
	}
	
	@Test(priority=2,groups= {"regression","functional"})
	void invalidusername() throws InterruptedException
	{
		Assert.assertTrue(driver.getCurrentUrl().contains("/login"));
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys("pranav");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("SuperSecretPassword!");
		Thread.sleep(2000);
		WebElement loginbtn =driver.findElement(By.xpath("//button[@id='submit-login']"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", loginbtn);
		Thread.sleep(2000);
		WebElement errormessage=driver.findElement(By.xpath("//b[normalize-space()='Your username is invalid!']"));
		Assert.assertEquals(errormessage.getText(), "Your username is invalid!");
		Assert.assertTrue(driver.getCurrentUrl().contains("/login"));
	}
	
	@Test(priority=3, groups= {"regression","functional"})
	void invalidpassword() throws InterruptedException
	{
		Assert.assertTrue(driver.getCurrentUrl().contains("/login"));
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys("practice");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Abcd@1234");
		Thread.sleep(2000);
		WebElement loginbtn =driver.findElement(By.xpath("//button[@id='submit-login']"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", loginbtn);
		Thread.sleep(2000);
		//WebElement errormessage=driver.findElement(By.xpath("//b[normalize-space()='Your password is invalid!']"));
		//Assert.assertEquals(errormessage.getText(), "Your password is invalid!");
		Assert.assertTrue(driver.getCurrentUrl().contains("/login"));	
	}
	
	@AfterClass()
	
	void quitbrowser()
	{
		driver.quit();
	}
	
	
}
