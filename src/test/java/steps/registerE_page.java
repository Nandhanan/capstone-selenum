package steps;

import org.openqa.selenium.By;

import com.relevantcodes.extentreports.LogStatus;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Allure;
import pageObject.login_page;
import utility.Screenshot;

public class registerE_page extends login_page{
	
	@When("he login with exist {string} and {string} and {string} and {string} and {string} and {string} and {string} and {string} and {string} and {string}")
	public void he_login_with_exist_and_and_and_and_and_and_and_and_and(String string, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, String string10) throws InterruptedException {
		  openWeb();
		
		  driver.findElement(By.linkText("Register")).click();
		  test = extent.startTest("register with exist");

		 
		    driver.findElement(By.id("customer.firstName")).sendKeys(string);
		    driver.findElement(By.id("customer.lastName")).sendKeys(string2);
		    driver.findElement(By.id("customer.address.street")).sendKeys(string3);
		    driver.findElement(By.id("customer.address.city")).sendKeys(string4);
		    driver.findElement(By.id("customer.address.state")).sendKeys(string5);
		    driver.findElement(By.id("customer.address.zipCode")).sendKeys(string6);
		    driver.findElement(By.id("customer.phoneNumber")).sendKeys(string7);
		    driver.findElement(By.id("customer.ssn")).sendKeys(string8);
		    driver.findElement(By.id("customer.username")).sendKeys(string9);
		    driver.findElement(By.id("customer.password")).sendKeys(string10);
		    driver.findElement(By.id("repeatedPassword")).sendKeys(string10);
		    driver.findElement(By.xpath("//*[@id=\"customerForm\"]/table/tbody/tr[13]/td[2]/input")).click();
		    Thread.sleep(3000);
	}
	@Then("he get a message1 as {string}")
	public void he_get_a_message1_as(String string) throws InterruptedException {
		
		
		try {
			driver.findElement(By.xpath("//*[contains(text(), 'Your account was created successfully. You are now logged in.')]"));
			System.out.println("completed");
			test.log(LogStatus.PASS, "Billpay is pass");	
			Allure.step("Valid Login Passed");
		}
		catch(Exception x) {
			System.out.println(string);
			Thread.sleep(3000);
			Screenshot img= new Screenshot();
			img.takeScreenshot(driver);
			test.log(LogStatus.FAIL, "Billpay is fail");
			 Allure.addAttachment("Valid Login Failed", x.getMessage());
	
		}
		
		
		driver.quit();
		extent.endTest(test);
		extent.flush();
		
		Thread.sleep(3000);
	   
	   
	}
}
