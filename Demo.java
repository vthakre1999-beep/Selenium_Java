package sample_testing;

import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;
//import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import com.aventstack.extentreports.ExtentTest;



public class Demo extends reporter {
    @Test
    public void sample() {

        ExtentTest test = extentReports.createTest("sample test","this is a demo test");

        test.info("test has started");


        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        driver.get("https://www.amazon.in/");
        System.out.println(driver.getTitle());
        test.pass("test has passed");
        driver.close();


    }
    
}
