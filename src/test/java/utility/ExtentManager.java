package utility;

import com.relevantcodes.extentreports.ExtentReports;

public class ExtentManager {
    private static ExtentReports extent;

    public static ExtentReports getInstance() {
        if (extent == null) {
            extent = new ExtentReports(
                "C:\\Users\\Administrator\\Desktop\\Testing selenium\\selenium demo\\CapstoneProject\\TestReports\\Capstonereport1.html",
                true
            );
        }
        return extent;
    }
}
