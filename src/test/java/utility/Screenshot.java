package utility;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class Screenshot {
    private static int add=111;
	
	public void takeScreenshot(WebDriver driver) {
	    try {
	    	File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	        FileUtils.copyFile(screenshot, new File("C:\\Users\\Administrator\\Desktop\\Testing selenium\\selenium demo\\CapstoneProject\\images\\capstoneEimg"+add+".jpeg"));
            add++;
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
}
