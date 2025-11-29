package steps;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

import com.relevantcodes.extentreports.LogStatus;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Allure;
import pageObject.contactupdate;
import utility.Screenshot;
import utility.externReport;

public class contactupdate_steps extends externReport{
	WebDriver driver=new EdgeDriver();
	
	Screenshot img= new Screenshot();
	
	contactupdate contact=new contactupdate(driver);
	@When("he update the fname as {string}")
	public void he_update_the_fname_as(String string) throws InterruptedException {
	
		contact.login();
		
		test = extent.startTest("contact update");
		//driver.findElement(By.linkText("Update Contact Info")).click();
		contact.update();
		
		WebElement fnameField= driver.findElement(By.name("customer.firstName"));
		fnameField.sendKeys(string);
		System.out.println(fnameField.getAttribute("value"));
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("//*[@id=\"updateProfileForm\"]/form/table/tbody/tr[8]/td[2]/input")).click();
		
	    
	}

	@Then("he navicates to success page")
	public void he_navicates_to_success_page() throws InterruptedException {
		
		
		try {
			driver.findElement(By.xpath("//*[contains(text(), 'Profile Updated')]"));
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
