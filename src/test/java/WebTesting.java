import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class WebTesting {
    WebDriver driver;

    @Test
    public void searchTest() throws InterruptedException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.bing.com/");
        WebElement element = driver.findElement(By.id("sb_form_q"));
        element.sendKeys("Akmal");
        element.submit();
        String title = driver.getTitle();
        System.out.println(title);
        assertEquals("Akmal - Search", title);
        driver.quit();
    }
}