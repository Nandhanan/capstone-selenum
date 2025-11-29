package steps;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import com.relevantcodes.extentreports.LogStatus;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Allure;
import pageObject.fundBy2Date;
import utility.Screenshot;
import utility.externReport;

public class fundBy2Date_steps extends externReport{

	WebDriver driver=new EdgeDriver();
	fundBy2Date fundby2date=new fundBy2Date(driver);
	
	@When("he enter the from date {string} and to date {string} click the fundtransaction button")
	public void he_enter_the_from_date_and_to_date_click_the_fundtransaction_button(String string, String string2) throws InterruptedException {
		
		fundby2date.login();
		
		test = extent.startTest("fund transaction by between 2 date");
		
		Thread.sleep(3000);
		driver.findElement(By.linkText("Find Transactions")).click();
		
		driver.findElement(By.id("fromDate")).sendKeys(string);
		driver.findElement(By.id("toDate")).sendKeys(string2);
		driver.findElement(By.id("findByDateRange")).click();
	}


	@Then("system displays the fundtransaction information by betwqqn two date")
	public void system_displays_the_fundtransaction_information_by_betwqqn_two_date() throws InterruptedException {
		
		
		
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
