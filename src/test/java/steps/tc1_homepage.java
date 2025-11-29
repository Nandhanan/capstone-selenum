package steps;


import com.relevantcodes.extentreports.LogStatus;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObject.login_page;


public class tc1_homepage extends login_page {
		
	@Given("the user in the home page")
	public void the_user_in_the_home_page() {
	  test = extent.startTest("Test 131");
	  
	  System.out.println("start");
	}
	
	@When("he launches the home page")
	public void he_launches_the_home_page() {
			login();
	}
	
	@Then("he should able to see all the linkes")
	public void he_should_able_to_see_all_the_linkes() throws InterruptedException {
		  System.out.println("completed");
		  
		  driver.quit();
		  test.log(LogStatus.PASS, "test 3 is pass");
		  extent.endTest(test);
		  extent.flush();
		  
		  Thread.sleep(3000);
	}

}
