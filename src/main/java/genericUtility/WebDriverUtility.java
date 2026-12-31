package genericUtility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class WebDriverUtility {
	public WebDriver driver;
	public static WebDriver sd;
	
	public WebDriver launchBrowser(String browser) throws Exception {

	  WebDriver driver = null;
	if (browser.equalsIgnoreCase("chrome")) {
		driver = new ChromeDriver();
	} else if (browser.equalsIgnoreCase("firefox")) {
		driver = new FirefoxDriver();
	} else if (browser.equalsIgnoreCase("edge")) {
		driver = new EdgeDriver();
	}

	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	FileUtility f = new FileUtility();
	driver.get(f.propertyData("url"));
	ThreadLocalObject.setDriver(driver);
		return driver;

}

public void dropDown(WebElement ele, int i) {
	Select s = new Select(ele);
	s.selectByIndex(i);
}

public void dropDown(WebElement ele, String value) {
	Select s = new Select(ele);
	s.selectByValue(value);
}
public void action(WebElement ele)
{
Actions a=new Actions(ThreadLocalObject.getDriver());
a.moveToElement(ele).perform();;
}

}
