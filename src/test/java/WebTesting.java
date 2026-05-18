import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class WebTesting {
    WebDriver driver;

    @BeforeEach
    public void setUp(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.bing.com/");
    }
    @Test
    public void searchTest() throws InterruptedException {
        WebElement searchBar = driver.findElement(By.id("sb_form_q"));
        searchBar.sendKeys("Akmal");
        searchBar.submit();
        String title = driver.getTitle();
        System.out.println(title);
        assertEquals("Akmal - Search", title);
        driver.quit();
    }

    @Test
    public void searchTest1(){
        SearchPage searchPage = new SearchPage(driver);
        searchPage.searching("Akmal");
        String title = driver.getTitle();
        System.out.println(title);
        assertEquals("Akmal - Search", title);
        driver.quit();
    }
}