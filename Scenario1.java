package sample_testing;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Scenario1 {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://www.booking.com");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

      
        try {
            WebElement closePopup = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//button[@aria-label='Dismiss sign-in info.']")));

            closePopup.click();

        } catch (Exception e) {

        }

        
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@data-testid='header-language-picker-trigger']"))).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[contains(text(),'English (US)')]"))).click();

        
        WebElement destination = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.name("ss")));

        destination.clear();
        destination.sendKeys("Stockholm");

      
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[@data-testid='autocomplete-result']"))).click();

     
        LocalDate checkIn = LocalDate.now().plusDays(5);
        LocalDate checkOut = LocalDate.now().plusDays(9);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        String checkInDate = checkIn.format(formatter);
        String checkOutDate = checkOut.format(formatter);

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[@data-date='" + checkInDate + "']"))).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[@data-date='" + checkOutDate + "']"))).click();

     
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(@data-testid,'occupancy-config')]"))).click();


        WebElement decreaseAdult = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//button[contains(@aria-label,'Decrease number of Adults')])[1]")));

        decreaseAdult.click();

        WebElement addChild = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(@aria-label,'Increase number of Children')]")));

        addChild.click();

       
        WebElement childAge = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//select[contains(@name,'age')]")));

        childAge.click();

        WebElement age8 = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//option[@value='8']")));

        age8.click();

 
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit']"))).click();

        System.out.println("Scenario 1 executed successfully");

    }
}

