import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class TestSelenium {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.youtube.com");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // Accept cookies if popup appears (sometimes shows)
        try {
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(text(),'Accept')]"))).click();
        } catch (Exception e) {
            // Ignore if not present
        }

        // Find search box
        WebElement searchBox = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.name("search_query")));

        searchBox.sendKeys("Believer Imagine Dragons");
        searchBox.submit();

        // Wait for results and click first video
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("video-title")));
        driver.findElements(By.id("video-title")).get(0).click();

        // Let song play for 20 seconds
        try {
            Thread.sleep(20000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        driver.quit();
    }
}