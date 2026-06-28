package sample_testing;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BookMyShowTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://in.bookmyshow.com/");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

       
        WebElement searchBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//input[@placeholder='Search for your city']")
                ));

      
        searchBox.sendKeys("Hyderabad");

      
        WebElement city = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//div[contains(@class,'sc-5d56x9-3 fHgdVi')]")
                ));

        city.click();

      
        String currentUrl = driver.getCurrentUrl();

        if(currentUrl.contains("hyderabad")) {
            System.out.println("Hyderabad page opened successfully");
        } else {
            System.out.println("Validation Failed");
        }

        driver.quit();
    }
}


