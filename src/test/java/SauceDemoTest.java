import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SauceDemoTest {
    WebDriver driver;

    public boolean isElementPresent(By locator) {
        return !driver.findElements(locator).isEmpty();
    }

    @BeforeEach
    public void setUp(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
    }

//    @Test
//    public void Login() throws InterruptedException {
//        driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.get("https://www.saucedemo.com/");
//        WebElement username = driver.findElement(By.id("user-name"));
//        username.sendKeys("standard_user");
//        WebElement password = driver.findElement(By.id("password"));
//        password.sendKeys("secret_sauce");
//        WebElement LoginButton = driver.findElement(By.id("login-button"));
//        LoginButton.click();
//        String title = driver.getTitle();
//        System.out.println(title);
//        assertEquals("Swag Labs", title);
//        driver.quit();
//    }
//    @Test
//    public void FailedLogin() throws InterruptedException {
//        driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.get("https://www.saucedemo.com/");
//        WebElement username = driver.findElement(By.id("user-name"));
//        username.sendKeys("standar_user");
//        WebElement password = driver.findElement(By.id("password"));
//        password.sendKeys("secret_sauce");
//        WebElement LoginButton = driver.findElement(By.id("login-button"));
//        LoginButton.click();
//        assertTrue(isElementPresent(By.cssSelector("[data-test='error']")));
//        driver.quit();
//    }
//@Test
//public void login2() {
//
//    // Validate logo
//    WebElement logo = driver.findElement(By.className("login_logo"));
//    assertTrue(logo.isDisplayed());
//
//    // Input username
//    WebElement usernameInput = driver.findElement(By.xpath("//div[@class='form_group'][1]/input"));
//    assertTrue(usernameInput.isDisplayed());
//    usernameInput.sendKeys("standard_user");
//
//    // Input password
//    WebElement passwordInput = driver.findElement(By.cssSelector("input#password"));
//    assertTrue(passwordInput.isDisplayed());
//    passwordInput.sendKeys("secret_sauce");
//
//    // Click login
//    WebElement loginButton = driver.findElement(By.cssSelector("#login-button"));
//    assertTrue(loginButton.isDisplayed());
//    loginButton.click();
//
//    // Validate URL
//    String actualUrl = driver.getCurrentUrl();
//    System.out.println(actualUrl);
//    assertEquals("https://www.saucedemo.com/inventory.html", actualUrl);
//
//    driver.quit();
//}
//    @Test
//    public void FailedLogin2() throws InterruptedException {
//        // Username (XPath)
//        WebElement username = driver.findElement(By.xpath("(//div[@class='form_group'])[1]/input"));
//        assertTrue(username.isDisplayed());
//        username.sendKeys("standar_user");
//
//        // Password (XPath)
//        WebElement password = driver.findElement(By.xpath("//input[@id='password']"));
//        assertTrue(password.isDisplayed());
//        password.clear();
//        password.sendKeys("secret_sauce");
//
//        // Login Button (CSS Selector)
//        WebElement loginButton = driver.findElement(By.cssSelector("#login-button"));
//        assertTrue(loginButton.isDisplayed());
//        loginButton.click();
//
//        // Validasi error muncul (CSS Selector tetap valid)
//        WebElement errorMessage = driver.findElement(By.cssSelector("[data-test='error']"));
//        assertTrue(errorMessage.isDisplayed());
//
//        driver.quit();
//    }
    @Test
    public void LoginTest(){
        LoginPageSauceDemo loginPageSauceDemo = new LoginPageSauceDemo(driver);
        loginPageSauceDemo.login("standard_user","secret_sauce" );
        String actualUrl = driver.getCurrentUrl();
        System.out.println(actualUrl);
        assertEquals("https://www.saucedemo.com/inventory.html", actualUrl);

        driver.quit();
    }

}