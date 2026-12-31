package ssObjectRepository;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.FileUtility;
import genericUtility.ThreadLocalObject;
import genericUtility.WebDriverUtility;

public class SSHomePage {
	WebDriver driver=ThreadLocalObject.getDriver();
	WebDriverUtility wb=new WebDriverUtility();
	FileUtility f=new FileUtility();
	@FindBy(id="buynow_fl")
	private WebElement buynow;
	
	public WebElement getBuynow() {
		return buynow;
	}
	
	@FindBy(id="btnDisabled")
	private WebElement disablebtn;
	
	public WebElement disablebtn() {
		return disablebtn;
	}



	@FindBy(partialLinkText="women")
	private WebElement women;
	
	@FindBy(xpath="//a[@id='cart' and @name='cart']")
	private WebElement cart;
	
	public WebElement getCart() {
		return cart;
	}



	@FindBy(xpath="//a[@id='women' and @name='women']")
	private WebElement women1;
	
	@FindBy(xpath="//a[text()='Kurtas & Suits']")
	private WebElement kurtas;
	
	@FindBy(partialLinkText ="Kurtas & Suits")
	private WebElement suits;
	
	@FindBy(xpath="//div[@class='cat_box__jl5G7']//div[@class='featuredProducts_cardFooter__B8KN4']//button[text()='add to cart']")
	private WebElement addcart;
	
	@FindBy(xpath="//button[@class='selectaddress_adneadd__cICdt']")
	private WebElement createaddress;
	
	@FindBy(name="Name")
	private WebElement name;
	
	@FindBy(id="House/Office Info")
	private WebElement house;
	
	@FindBy(id="Street Info")
	private WebElement street;
	
	@FindBy(id="Landmark")
	private WebElement landmark;

	@FindBy(id="Pincode")
	private WebElement pin;

	public WebElement getName() {
		return name;
	}
	public WebElement getHouse() {
		return house;
	}
	public WebElement getStreet() {
		return street;
	}
	public WebElement getLandmark() {
		return landmark;
	}
	public WebElement getPin() {
		return pin;
	}
	public WebElement getPhno() {
		return phno;
	}



	@FindBy(id="Phone Number")
	private WebElement phno;
	
	
	
	
	
	
	public WebElement getAddcart() {
		return addcart;
	}
	public SSHomePage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	public WebElement getCreateaddress() {
		return createaddress;
	}
	public WebElement getWomen() {
		return women;
	}
	public WebElement getKurtas() {
		return kurtas;
	}
	public WebElement getSuits() {
		return suits;
	}
	
	
	
	public void clickKurtasAndSuits() throws InterruptedException
	{
		Actions a=new Actions(ThreadLocalObject.getDriver());
		Thread.sleep(3000);
		a.moveToElement(women1).perform();
		Thread.sleep(5000);
		a.moveToElement(kurtas).perform();
		Thread.sleep(3000);
		a.click().perform();
		
		
	}
	

	
	public void addToCart() throws InterruptedException
	{Actions a=new Actions(ThreadLocalObject.getDriver());
	Thread.sleep(3000);
    a.moveToElement(addcart).perform();
	a.click().perform();
	
	}
	
	public void buyProduct()
	{Actions a=new Actions(ThreadLocalObject.getDriver());
	a.moveToElement(cart).click().perform();
	a.moveToElement(buynow).click().perform();
	
	}
	
	public void addAddress() throws Exception
	{Actions a=new Actions(ThreadLocalObject.getDriver());
	a.moveToElement(createaddress).click().perform();
	a.click(name).sendKeys(f.propertyData("name")).perform();
	a.click(house).sendKeys(f.propertyData("house")).perform();
	a.click(street).sendKeys(f.propertyData("street")).perform();
	a.click(landmark).sendKeys(f.propertyData("landmark")).perform();
	a.click(pin).sendKeys(f.propertyData("pin")).perform();
	a.click(phno).sendKeys(f.propertyData("phno")).perform();
	
	JavascriptExecutor js=(JavascriptExecutor)ThreadLocalObject.getDriver();
	js.executeScript("arguments[0].click()",disablebtn());
	
		
	}

}
