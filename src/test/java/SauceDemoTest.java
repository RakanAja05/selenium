import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import static jdk.internal.vm.vector.VectorSupport.test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SauceDemoTest {
    WebDriver driver;

    public boolean isElementPresent(By locator) {
        return !driver.findElements(locator).isEmpty();
    }

    @Test
    public void Login() throws InterruptedException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
        WebElement username = driver.findElement(By.id("user-name"));
        username.sendKeys("standard_user");
        WebElement password = driver.findElement(By.id("password"));
        password.sendKeys("secret_sauce");
        WebElement LoginButton = driver.findElement(By.id("login-button"));
        LoginButton.click();
        String title = driver.getTitle();
        System.out.println(title);
        assertEquals("Swag Labs", title);
        driver.quit();
    }
    @Test
    public void FailedLogin() throws InterruptedException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
        WebElement username = driver.findElement(By.id("user-name"));
        username.sendKeys("standar_user");
        WebElement password = driver.findElement(By.id("password"));
        password.sendKeys("secret_sauce");
        WebElement LoginButton = driver.findElement(By.id("login-button"));
        LoginButton.click();
        assertTrue(isElementPresent(By.cssSelector("[data-test='error']")));
        driver.quit();
    }
}