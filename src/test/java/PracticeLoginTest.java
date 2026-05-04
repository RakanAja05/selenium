import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class PracticeLoginTest {
    WebDriver driver;

    @Test
    public void LoginTest() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://practicetestautomation.com/practice-test-login/");

        // Input username
        WebElement username = driver.findElement(By.id("username"));
        username.sendKeys("student");

        // Input password
        WebElement password = driver.findElement(By.id("password"));
        password.sendKeys("Password123");

        // Klik login
        WebElement loginButton = driver.findElement(By.id("submit"));
        loginButton.click();

        // 1. Verify URL
        String currentURL = driver.getCurrentUrl();
        assertTrue(currentURL.contains("practicetestautomation.com/logged-in-successfully/"));

        // 2. Verify text "Congratulations"
        WebElement successText = driver.findElement(By.cssSelector("p[class='has-text-align-center'] strong"));
        assertTrue(successText.getText().contains("Congratulations"));

        // 3. Verify tombol logout
        WebElement logoutButton = driver.findElement(By.xpath("(//a[normalize-space()='Log out'])[1]"));
        assertTrue(logoutButton.isDisplayed());

        driver.quit();
    }
}