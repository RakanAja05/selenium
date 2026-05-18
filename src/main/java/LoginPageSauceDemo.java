import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginPageSauceDemo extends BasePage {

    public LoginPageSauceDemo(WebDriver driver) {
        super(driver);
    }

    By UsernameInput = By.xpath("(//div[@class='form_group'])[1]/input");
    By PasswordInput = By.xpath("//input[@id='password']");
    By LoginButton = By.cssSelector("#login-button");

    public void inputUsername(String username){
        input(UsernameInput,username);
    }

    public void inputPassword(String password){
        input(PasswordInput,password);
    }

    public void login(String username, String password){
        inputUsername(username);
        inputPassword(password);
        click(LoginButton);
    }
}