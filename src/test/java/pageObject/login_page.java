package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import utility.externReport;

public class login_page extends externReport{
	
	
	public static  WebDriver driver;
	
	public void openWeb() {
		driver=new EdgeDriver();
		driver.get("https://parabank.parasoft.com/parabank/index.htm");
	}
	
	public void login() {
		
		driver=new EdgeDriver();
		driver.get("https://parabank.parasoft.com/parabank/index.htm");
		driver.findElement(By.name("username")).sendKeys("ustuser1");
		driver.findElement(By.name("password")).sendKeys("Pass@123");
		driver.findElement(By.xpath("//*[@id=\"loginPanel\"]/form/div[3]/input")).click();
	}
	
}
