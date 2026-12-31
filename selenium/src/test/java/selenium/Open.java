package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Open {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://openelis-global.org/getting-started/demo/");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//a[text()='Launch the live demo']")).click();
		driver.findElement(By.id("loginName")).sendKeys("admin");
		driver.findElement(By.id("password")).sendKeys("adminADMIN!");
		driver.findElement(By.xpath("//button[text()='Login']")).click();
		Thread.sleep(5000);
	 driver.findElement(By.xpath("//ul[@class='cds--side-nav__items']/li[3]")).click();
	 driver.findElement(By.id("menu_patient_add_or_edit_nav")).click();
	 driver.findElement(By.id("newPatient")).click();
	 driver.findElement(By.id("nationalId")).sendKeys("IND1234523");
	 driver.findElement(By.id("firstName")).sendKeys("vinay");
	 driver.findElement(By.xpath("//span[text()='Female']")).click();
	 driver.findElement(By.id("date-picker-default-id")).sendKeys("04/05/1992");
	 driver.findElement(By.id("submit")).click();
	 

	 
	 
	 
		
		
		
	
		
		

	}

}
