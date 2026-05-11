import junit.framework.Assert;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class HeroKuAppTest {
    WebDriver driver;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/");
    }

    @AfterEach
    public void quit(){
        driver.quit();
    }

    @Test
    public void HoverTest() throws InterruptedException {
        Actions action = new Actions(driver);
        WebElement hoverButton = driver.findElement(By.xpath("(//a[normalize-space()='Hovers'])[1]"));
        action.moveToElement(hoverButton).click().perform();
        WebElement FirstImage = driver.findElement(By.xpath("//div[@class='example']//div[1]//img[1]"));
        action.moveToElement(FirstImage).perform();
        WebElement name = driver.findElement(By.xpath("//h5[normalize-space()='name: user1']"));
        String caption = name.getText();
        Assert.assertEquals("name: user1", caption);
    }

    @Test
    public void KeyPressTest(){
        Actions action = new Actions(driver);
        WebElement KeyButton = driver.findElement(By.xpath("//a[normalize-space()='Key Presses']"));
        action.moveToElement(KeyButton).click().perform();
        WebElement input = driver.findElement(By.xpath("//input[@id='target']"));
        action.moveToElement(input).click().perform();
        action.sendKeys(Keys.SHIFT).perform();
        WebElement hasil = driver.findElement(By.xpath("//p[@id='result']"));
        String text = hasil.getText();
        Assert.assertEquals("You entered: SHIFT", text);
    }

    @Test
    public void DragAndDropTest(){
        Actions action = new Actions(driver);
        WebElement DragButton = driver.findElement(By.xpath("//a[normalize-space()='Drag and Drop']"));
        action.moveToElement(DragButton).click().perform();
        WebElement BoxA = driver.findElement(By.xpath("//div[@id='column-a']"));
        WebElement BoxB = driver.findElement(By.xpath("//div[@id='column-b']"));
        action.dragAndDrop(BoxA, BoxB).perform();
        String textBoxB = BoxB.getText();
        Assert.assertTrue(textBoxB.contains("A"));
    }
}
