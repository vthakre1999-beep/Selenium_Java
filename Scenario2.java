package sample_testing;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.  
WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Scenario2 {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://www.booking.com");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement destination = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.name("ss")));

        destination.sendKeys("Stockholm");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[@data-testid='autocomplete-result']"))).click();

        
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit']"))).click();

        
        WebElement minBudget = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@id='price_filter_min']")));

        minBudget.clear();
        minBudget.sendKeys("2000");

       
        WebElement maxBudget = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@id='price_filter_max']")));

        maxBudget.clear();
        maxBudget.sendKeys("10000");

       
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@data-testid='price-filter-submit']"))).click();

      
        WebElement breakfastIncluded = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[contains(text(),'Breakfast included')]")));

        breakfastIncluded.click();

       
        WebElement showResults = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(text(),'Show results')]")));

        showResults.click();

        System.out.println("Scenario 2 executed successfully");

    }
}