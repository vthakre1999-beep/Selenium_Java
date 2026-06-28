package sample_testing;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.google.common.base.Function;


import org.openqa.selenium.NoSuchElementException;

import java.time.Duration;

public class project {
    public static void main(String[] args) throws InterruptedException{
        WebDriverManager.chromedriver().setup();
     
        WebDriver driver = new ChromeDriver(); 

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        driver.get("https://www.amazon.in/");

        driver.manage().window().maximize();

        driver.findElement(By.id("twotabsearchtextbox")).sendKeys("iPhone");

        driver.findElement(By.id("nav-search-submit-button")).click();

        //WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

       // WebElement firstProduct = wait.until(
               // ExpectedConditions.elementToBeClickable(
                   //   By.xpath("(//h2)[1]/a")));
        //firstProduct.click();

         /*FluentWait<WebDriver> wait = new FluentWait<>(driver)
        .withTimeout(Duration.ofSeconds(30))
        .pollingEvery(Duration.ofSeconds(2))
        .ignoring(Exception.class);*/

        WebElement product = wait.until(new Function<WebDriver, WebElement>() {
            public WebElement apply(WebDriver driver) {
                return driver.findElement(
                        By.xpath("(//div[@data-component-type='s-search-result']//h2/a)[1]"));
            }
        });

       // product.click();

        for (String windowHandle : driver.getWindowHandles()) {
            driver.switchTo().window(windowHandle);
        }
        WebElement title = driver.findElement(By.id("productTitle"));
        System.out.println("Product Title: " + title.getText());

        
        WebElement price = driver.findElement(By.className("a-price-whole"));
        System.out.println("Price: " + price.getText());

       
        WebElement addToCart =
                driver.findElement(By.id("add-to-cart-button"));

        if (addToCart.isDisplayed()) {
            System.out.println("Add to Cart button is visible");
        }

        
        addToCart.click();

        System.out.println("Product added to cart successfully");

        

        
        driver.quit();
    }
}
    

