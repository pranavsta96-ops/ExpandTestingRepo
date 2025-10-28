package PracticeTestNG.ExpandTesting;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MainClass {

	WebDriver driver;
	

	public void launchbrowser()
	{
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));				
		driver.get("https://practice.expandtesting.com/register");
		driver.manage().window().maximize();
	}
	
	
}
