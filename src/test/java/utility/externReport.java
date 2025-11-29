package utility;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;

public class externReport {
	
	
	public static ExtentReports extent;
    public static ExtentTest test;
    
    
       
  

@BeforeSuite
public static void beforeSuite() 
{
	  extent = new ExtentReports ("C:\\Users\\Administrator\\Desktop\\Testing selenium\\selenium demo\\CapstoneProject\\TestReports\\Capstonereport1.html", true);
}

@AfterSuite
public static void afterSuite() 
{
	  extent.flush();
	 extent.close();
}


}
