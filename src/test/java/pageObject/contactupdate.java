package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utility.externReport;

public class contactupdate extends externReport{


	 WebDriver driver;
	
	public contactupdate(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements( driver,this);
		}

	 
	 @FindBy(name="username")
	 WebElement username;
	 
	 @FindBy(name="password")
	 WebElement password;
	 
	 @FindBy(xpath="//*[@id=\\\"loginPanel\\\"]/form/div[3]/input")
	 WebElement logbutton;
	
	public void login() {

		driver.get("https://parabank.parasoft.com/parabank/index.htm");
		username.sendKeys("ustuser1");
		password.sendKeys("Pass@123");
		driver.findElement(By.xpath("//*[@id=\"loginPanel\"]/form/div[3]/input")).click();
	}
	
	
	@FindBy(linkText="Update Contact Info")
	WebElement updatebutton;
	
	
	public void update() {
		updatebutton.click();
	}
}
