package steps;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import com.relevantcodes.extentreports.LogStatus;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Allure;
import pageObject.fundBydate;
import utility.Screenshot;
import utility.externReport;

public class fundBydate_steps extends externReport{
	
	WebDriver driver=new EdgeDriver();
	fundBydate fundbydate=new fundBydate(driver);
	
	@When("he enter the date {string} and click the fundtransaction button")
	public void he_enter_the_date_and_click_the_fundtransaction_button(String string) throws InterruptedException {		
		fundbydate.login();
		test = extent.startTest("fund transaction by date");
		
		Thread.sleep(3000);
		driver.findElement(By.linkText("Find Transactions")).click();
		
		driver.findElement(By.id("transactionDate")).sendKeys(string);
		driver.findElement(By.id("findByDate")).click();
	}

	@Then("system displays the fundtransaction information by date")
	public void system_displays_the_fundtransaction_information_by_date() throws InterruptedException {
		
		
		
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
