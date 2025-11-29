package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class biilIn{
	

	 WebDriver driver;

		public biilIn(WebDriver driver) {
			this.driver=driver;
			PageFactory.initElements( driver,this);
		}

	 
	 @FindBy(name="username")
	 WebElement username;
	 
	 @FindBy(name="password")
	 WebElement password;
	 
	
	public void login() {

		driver.get("https://parabank.parasoft.com/parabank/index.htm");
		username.sendKeys("ustuser1");
		password.sendKeys("Pass@123");
		driver.findElement(By.xpath("//*[@id=\"loginPanel\"]/form/div[3]/input")).click();
	}
	
	@FindBy(linkText="Bill Pay")
	WebElement billpaybutton;
	
	public void billpay() {
		billpaybutton.click();
	}
	
	@FindBy(xpath="//*[@id=\\\"billpayForm\\\"]/form/table/tbody/tr[14]/td[2]/input")
	WebElement submit;
	
	public void submit() {
		submit.click();
	}

}
