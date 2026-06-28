package sample_testing;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;

public class AmazonProductTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://www.amazon.in/");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

     
        WebElement searchBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("twotabsearchtextbox")
                ));

      
        searchBox.sendKeys("iphone");

        driver.findElement(By.id("nav-search-submit-button")).click();

       
       /*WebElement firstProduct = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("(//h2//a)[1]")
                ));/* */
        WebElement firstProduct = wait.until(
        ExpectedConditions.elementToBeClickable(
                By.xpath("(//a[contains(@class,'a-link-normal') and contains(@class,'s-line-clamp-2')])[1]")
        ));

firstProduct.click();

       
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(1));

        Actions act = new Actions(driver);
        WebElement title = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("productTitle")
                ));

        System.out.println("Product Title: " + title.getText());

        WebElement price = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//span[contains(@class,'a-price-whole')]")
                ));

      
        act.moveToElement(price).perform();

       
        if(price.isDisplayed()) {
            System.out.println("Price is visible: " + price.getText());
        }

     
        WebElement addToCart = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("add-to-cart-button")
                ));

     
        act.moveToElement(addToCart).perform();

     
        addToCart.click();

        System.out.println("Product added to cart successfully");

        driver.quit();
    }
}