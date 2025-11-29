import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features={"features/fundtransaction.feature"}, glue = {"steps"},
plugin = {
        "pretty",
        "html:target/cucumber-reports.html",
        "json:target/cucumber.json",
        "io.qameta.allure.cucumber6jvm.AllureCucumber6Jvm"  
    },
    monochrome = true)
public class testrunner4 extends AbstractTestNGCucumberTests {
	

}