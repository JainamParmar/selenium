import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class ResumeClickTest {

    @Test
    public void clickResumeButton() {

        System.out.println("Starting Resume Button Test...");

        // Launch Chrome
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Open your portfolio website
        driver.get("https://jainam-parmar-w4ub.vercel.app/");

        // Wait setup
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Wait until Resume button is clickable and click it
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(text(),'Resume')]")
        )).click();

        System.out.println("Resume button clicked successfully.");

        // Optional: wait to observe (remove in real tests)
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Close browser
        driver.quit();
    }
}