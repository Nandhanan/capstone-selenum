package steps;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import com.relevantcodes.extentreports.LogStatus;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Allure;
import pageObject.fundByAmount;
import utility.Screenshot;
import utility.externReport;

public class fundByAmount_steps extends externReport{
	
	WebDriver driver=new EdgeDriver();
	fundByAmount fundbyamount=new fundByAmount(driver);
	

	@When("he enter the amount {string} and click the fundtransaction button")
	public void he_enter_the_amount_and_click_the_fundtransaction_button(String string) throws InterruptedException {
		
		fundbyamount.login();
		test = extent.startTest("fund transaction by amount");
		
		Thread.sleep(3000);
		driver.findElement(By.partialLinkText("Find Transactions")).click();
		
		driver.findElement(By.id("amount")).sendKeys(string);
		driver.findElement(By.id("findByAmount")).click();
	}

	@Then("system displays the fundtransaction information by amount")
	public void system_displays_the_fundtransaction_information_by_amount() throws InterruptedException {
		
		try {
			driver.findElement(By.xpath("//*[contains(text(), 'Transaction Results')]"));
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
	    
		
		driver.quit();
	    extent.endTest(test);
	    extent.flush();
	    
	    Thread.sleep(3000);
		
	}

}
