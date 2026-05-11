import junit.framework.Assert;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class TestExceptions {

    WebDriver driver;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://practicetestautomation.com/practice-test-exceptions/");
    }

    @AfterEach
    public void quit() {
        driver.quit();
    }

    // =========================
    // NoSuchElementException
    // =========================

    // NEGATIVE TEST
    @Test
    public void NoSuchElementExceptionTest() {
        Assertions.assertThrows(NoSuchElementException.class, () -> {
            driver.findElement(By.xpath("//div[@id='row2']//input[@type='text']"));
        });
    }

    // POSITIVE TEST
    @Test
    public void NoSuchElementExceptionPositiveTest() {

        WebDriverWait wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(10)
        );

        WebElement addButton = driver.findElement(By.id("add_btn"));
        addButton.click();

        WebElement input2 = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[@id='row2']//input[@type='text']")
                )
        );

        Assertions.assertTrue(input2.isDisplayed());
    }

    // =========================
    // ElementNotInteractableException
    // =========================

    // NEGATIVE TEST
    @Test
    public void ElementNotInteractableExceptionTest(){

        Assertions.assertThrows(
                ElementNotInteractableException.class,
                () -> {
                    WebDriverWait wait = new WebDriverWait(
                            driver,
                            Duration.ofSeconds(10)
                    );

                    // Step 2: Click Add button
                    WebElement addButton = driver.findElement(By.id("add_btn"));
                    addButton.click();

                    // Step 3: Wait for second row to load
                    WebElement input2 = wait.until(
                            ExpectedConditions.visibilityOfElementLocated(
                                    By.xpath("//div[@id='row2']//input[@type='text']")
                            )
                    );

                    // Step 4: Type text
                    input2.sendKeys("Burger");

                    // Step 5: Sengaja klik Save yang invisible (index 0)
                    // → ini yang memicu ElementNotInteractableException
                    List<WebElement> saveButtons = driver.findElements(By.name("Save"));
                    saveButtons.get(0).click();
                }
        );
    }

    // POSITIVE TEST
    @Test
    public void ElementNotInteractableExceptionPositiveTest() {

        Actions action = new Actions(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement addButton = driver.findElement(By.id("add_btn"));
        action.moveToElement(addButton).click().perform();

        WebElement input2 = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//div[@id='row2']//input[@type='text']")
                )
        );

        input2.sendKeys("Burger");

        Assert.assertEquals("Burger", input2.getAttribute("value"));
    }

    // =========================
    // InvalidElementStateException
    // =========================

    // NEGATIVE TEST
    @Test
    public void InvalidElementStateExceptionTest() {

        Assertions.assertThrows(InvalidElementStateException.class, () -> {

            WebElement inputField = driver.findElement(
                    By.xpath("//div[@id='row1']//input")
            );

            inputField.sendKeys(Keys.ENTER);
            inputField.clear();
        });
    }

    // POSITIVE TEST
    @Test
    public void InvalidElementStateExceptionPositiveTest() {

        WebDriverWait wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(10)
        );

        WebElement editButton = driver.findElement(By.id("edit_btn"));
        editButton.click();

        WebElement inputField = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//div[@id='row1']//input")
                )
        );

        inputField.clear();
        inputField.sendKeys("Burger");

        Assertions.assertEquals(
                "Burger",
                inputField.getAttribute("value")
        );
    }

    // =========================
    // StaleElementReferenceException
    // =========================

    // NEGATIVE TEST
    @Test
    public void StaleElementReferenceExceptionTest() {

        Assertions.assertThrows(StaleElementReferenceException.class, () -> {

            WebElement instructions = driver.findElement(
                    By.id("instructions")
            );

            driver.navigate().refresh();

            instructions.getText();
        });
    }

    // POSITIVE TEST
    @Test
    public void StaleElementReferenceExceptionPositiveTest() {

        WebElement instructions = driver.findElement(
                By.id("instructions")
        );

        String text = instructions.getText();

        Assert.assertFalse(text.isEmpty());
    }

    // =========================
    // TimeoutException
    // =========================

    // NEGATIVE TEST
    @Test
    public void TimeoutExceptionTestFailed() {

        Assertions.assertThrows(TimeoutException.class, () -> {

            WebDriverWait wait = new WebDriverWait(
                    driver,
                    Duration.ofSeconds(1)
            );

            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.id("row2")
                    )
            );
        });
    }

    // POSITIVE TEST
    @Test
    public void TimeoutExceptionPositiveTest() {

        WebDriverWait wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(10)
        );

        WebElement addButton = driver.findElement(By.id("add_btn"));
        addButton.click();

        WebElement input2 = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[@id='row2']//input")
                )
        );

        Assert.assertTrue(input2.isDisplayed());
    }
}