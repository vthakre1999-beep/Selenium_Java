package sample_testing;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class LoginTest {
    public static void main(String[] args) throws InterruptedException{
        WebDriverManager.chromedriver().setup();
     
        WebDriver driver = new ChromeDriver(); 
        
        driver.get("https://www.amazon.in/");

        driver.manage().window().maximize();

        driver.findElement(By.className("nav-input nav-progressive-attribute")).sendKeys("iPhone17");

        driver.findElement(By.className("nav-search-submit nav-sprite")).click();

        driver.findElement(By.cssSelector("h2 a")).click();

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

        Thread.sleep(3000);

        
        driver.quit();
    }
}
    

