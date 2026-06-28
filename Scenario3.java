package sample_testing;


import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Scenario3 {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://www.booking.com");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

       

        WebElement destination = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.name("ss")));

        destination.sendKeys("Stockholm");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[@data-testid='autocomplete-result']"))).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit']"))).click();

        
        try {

            WebElement breakfast = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//div[contains(text(),'Breakfast included')]")));

            breakfast.click();

        } catch (Exception e) {

            System.out.println("Breakfast filter not found");
        }

        
        List<WebElement> ratingsList = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                By.xpath("//div[@data-testid='review-score']/div")));

        List<Double> ratingValues = new ArrayList<>();

        double lowestRating = Double.MAX_VALUE;
        String lowestRatedHotel = "";

        for (WebElement ratingElement : ratingsList) {

            try {

                String ratingText = ratingElement.getText().trim();

                if (!ratingText.isEmpty()) {

                    double rating = Double.parseDouble(ratingText);

                    ratingValues.add(rating);

                    if (rating < lowestRating) {

                        lowestRating = rating;

                       
                        WebElement hotelName = ratingElement.findElement(
                                By.xpath("./ancestor::div[@data-testid='property-card']//div[@data-testid='title']"));

                        lowestRatedHotel = hotelName.getText();
                    }
                }

            } catch (Exception e) {

                System.out.println("Unable to read rating");
            }
        }

       
        System.out.println("All Ratings : " + ratingValues);

  
        System.out.println("Lowest Rating : " + lowestRating);
        System.out.println("Lowest Rated Property : " + lowestRatedHotel);

        driver.quit();
    }
}
