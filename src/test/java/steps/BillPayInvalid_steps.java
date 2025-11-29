package steps;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.relevantcodes.extentreports.LogStatus;
import io.qameta.allure.Allure;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObject.biilIn;
import utility.Screenshot;
import utility.externReport;

public class BillPayInvalid_steps extends externReport{
    
	//externReport nam=new externReport();
	
	WebDriver driver=new FirefoxDriver();
	biilIn bill=new biilIn(driver);
	
	@When("he login with invalid {string} and {string} and {string} and {string} and {string} and {string} and {string} and {string}")
	public void he_login_with_invalid_and_and_and_and_and_and_and(String string, String string2, String string3, String string4, String string5, String string6, String string7, String string8) throws InterruptedException {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		bill.login();
		Thread.sleep(3000);
		//driver.findElement(By.linkText("Bill Pay")).click();
		bill.billpay();
		
		driver.findElement(By.name("payee.name")).sendKeys(string);
		driver.findElement(By.name("payee.address.street")).sendKeys(string2);
		driver.findElement(By.name("payee.address.city")).sendKeys(string3);
		driver.findElement(By.name("payee.address.state")).sendKeys(string4);
		driver.findElement(By.name("payee.address.zipCode")).sendKeys(string5);
		driver.findElement(By.name("payee.phoneNumber")).sendKeys(string6);
		driver.findElement(By.name("payee.accountNumber")).sendKeys(string7);
		driver.findElement(By.name("verifyAccount")).sendKeys(string7);
		driver.findElement(By.name("amount")).sendKeys(string8);
		
		driver.findElement(By.xpath("//*[@id=\"billpayForm\"]/form/table/tbody/tr[14]/td[2]/input")).click();
		//bill.submit();
		
	}

	@Then("he get a message as {string}")
	public void he_get_a_message_as(String string) throws InterruptedException {
		test = extent.startTest("Billpay with invalid");
		try {
			driver.findElement(By.xpath("//*[contains(text(), 'Bill Payment Complete')]"));
			System.out.println(string);
			Thread.sleep(3000);
			Screenshot img= new Screenshot();
			img.takeScreenshot(driver);
			test.log(LogStatus.FAIL, "Billpay is fail");
			Allure.step("Valid Login Passed");
			
				
		}
		catch(Exception x) {
			
			test.log(LogStatus.PASS, "Billpay is pass");
	        Allure.addAttachment("Valid Login Failed", x.getMessage());
		}
		 
		extent.endTest(test);
		extent.flush();
	    driver.quit();
	    
	    Thread.sleep(3000);
	    
	    
	}
}
