package genericUtility;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;


import ssObjectRepository.LoginPage;

public class SSBaseClass{
	
WebDriver driver;
WebDriverUtility wb=new WebDriverUtility();


	@BeforeClass
	public void beforeClass() throws Exception
	{
	
		wb.launchBrowser("chrome");
		
	
	}

	@BeforeMethod
	public void beforeMethod() throws Exception {
		LoginPage l=new LoginPage(ThreadLocalObject.getDriver());
		l.login();

	}

	@AfterMethod
	public void logout() throws InterruptedException 
	{
		LoginPage lp=new LoginPage(ThreadLocalObject.getDriver());
		lp.logOut();
	}
	
	@AfterClass
	public void quitBrowser()
	{
	ThreadLocalObject.getDriver().quit();
	}
	
	
	
	}


