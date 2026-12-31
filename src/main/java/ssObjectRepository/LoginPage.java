package ssObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.FileUtility;
import genericUtility.SSBaseClass;
import genericUtility.ThreadLocalObject;
import genericUtility.WebDriverUtility;

public class LoginPage extends SSBaseClass {
	
WebDriver driver=ThreadLocalObject.getDriver();
WebDriverUtility wb=new WebDriverUtility();
	 FileUtility f=new FileUtility();
	@FindBy(id="loginBtn")
	private WebElement loginbtn;
	
	@FindBy(id="Email")
	private WebElement email;
	
	@FindBy(id="Password")
	private WebElement pw;
	@FindBy(id="Login")
	private WebElement login;
	
	@FindBy(xpath="//div[@class='MuiAvatar-root MuiAvatar-circular MuiAvatar-colorDefault css-bjoz8z' and text()='v']")
	private WebElement profile_icon;
	
	@FindBy(xpath="(//li[@class='MuiButtonBase-root MuiMenuItem-root MuiMenuItem-gutters css-1km1ehz'])[6]")
	private WebElement logout;
	
	
	public WebElement getLogout() {
		return logout;
	}

	public WebElement getProfile_icon() {
		return profile_icon;
	}

	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	public WebElement getLogin() {
		return login;
	}

	

	public WebElement getLoginbtn() {
		return loginbtn;
	}

	public WebElement getEmail() {
		return email;
	}

	public WebElement getPw() {
		return pw;
	}
	
	
	public void login() throws Exception
	{  
		Thread.sleep(3000);
		getLoginbtn().click();
		getEmail().sendKeys(f.propertyData("email"));
		getPw().sendKeys(f.propertyData("pw"));
		getLogin().click();
		
	}
	
	public void logOut() throws InterruptedException
	{   Thread.sleep(3000);
		getProfile_icon().click();
	     Actions a=new Actions(ThreadLocalObject.getDriver());
	     Thread.sleep(3000);
	     a.moveToElement(getLogout()).perform();
		 getLogout().click();
		
	}
	
	
	
	
	

	


}
