package sample_testing;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.time.Duration;

public class ProjectThird {

    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        try {
          
            driver.get("https://www.makemytrip.com/");
            driver.manage().window().maximize();

            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            
            try {
                driver.findElement(By.xpath("//span[@data-cy='closeModal']")).click();
            } catch (Exception e) {
                System.out.println("Popup not displayed");
            }

            driver.findElement(By.id("fromCity")).click();
            driver.findElement(By.xpath("//input[@placeholder='From']")).sendKeys("Delhi");
            driver.findElement(By.xpath("//p[contains(text(),'Delhi')]")).click();

         
            driver.findElement(By.id("toCity")).click();
            driver.findElement(By.xpath("//input[@placeholder='To']")).sendKeys("Mumbai");
            driver.findElement(By.xpath("//p[contains(text(),'Mumbai')]")).click();

          
            driver.findElement(By.xpath("//div[@aria-label='Tue Jun 10 2026']")).click();

          
            driver.findElement(By.xpath("//a[contains(text(),'Search')]")).click();

            WebElement resultsHeader = driver.findElement(By.xpath("//p[contains(text(),'Flights from')]"));

            Assert.assertTrue(resultsHeader.isDisplayed(), "Results page not displayed");

            System.out.println("Search flow validated successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}