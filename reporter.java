package sample_testing;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class reporter {

    static ExtentReports extentReports;
    static ExtentSparkReporter sparkReporter;

    public void setup()
    {
        extentReports = new ExtentReports();
        sparkReporter = new ExtentSparkReporter("target/extentReport.html");
        extentReports.attachReporter(sparkReporter);
      
    }
    
}
