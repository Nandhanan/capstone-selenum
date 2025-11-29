package steps;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import com.relevantcodes.extentreports.LogStatus;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Allure;
import pageObject.billV;
import utility.Screenshot;
import utility.externReport;

public class BillPayValid_steps extends externReport{
	
	WebDriver driver=new EdgeDriver();
	billV bill=new billV(driver);
	@When("he pay with valid {string} and {string} and {string} and {string} and {string} and {string} and {string} and {string}")
	public void he_pay_with_valid_and_and_and_and_and_and_and(String string, String string2, String string3, String string4, String string5, String string6, String string7, String string8) throws InterruptedException {

		bill.login();
		Thread.sleep(3000);
		driver.findElement(By.linkText("Bill Pay")).click();
		//bill.billpay();
		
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

	@Then("he navicates to succes page")
	public void he_navicates_to_succes_page() throws InterruptedException {
		test = extent.startTest("BillPay with valid");
        
        
        try {
			driver.findElement(By.xpath("//*[contains(text(), 'Bill Payment Complete')]"));
			System.out.println("completed");
			test.log(LogStatus.PASS, "Billpay is pass");
			Allure.step("Valid Login Passed");
		}
		catch(Exception x) {
			
			Thread.sleep(3000);
			Screenshot img= new Screenshot();
			img.takeScreenshot(driver);
			test.log(LogStatus.FAIL, "Billpay is fail");
			 Allure.addAttachment("Valid Login Failed", x.getMessage());
	
		}

		  extent.endTest(test);
		  extent.flush();
 
		driver.quit();
		Thread.sleep(3000);

	}
	
}
