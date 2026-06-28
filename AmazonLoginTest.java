package sample_testing;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AmazonLoginTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://www.amazon.in/");

       
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        
        WebElement helloSignIn = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("nav-link-accountList")
                ));

        Actions act = new Actions(driver);
        act.moveToElement(helloSignIn).perform();

      
        WebElement signInBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//span[@class='nav-action-inner']")
                ));

        signInBtn.click();

      
        WebElement emailBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("ap_email_login")
                ));

        emailBox.sendKeys("www.invalidemail.com");

     
        driver.findElement(By.id("continue")).click();

        WebElement errorMsg = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[contains(@class,'a-box a-alert-inline a-alert-inline-error a-spacing-top-small')]")
                ));

        String actualMessage = errorMsg.getText();

        if(actualMessage.contains("Enter a valid email")) {
            System.out.println("Invalid Email Error Displayed");
        } else {
            System.out.println("Test Failed");
        }

       
        driver.quit();
    }
}
