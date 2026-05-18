import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ResultPage {
    private WebDriver driver;

    By searchBar = By.id("sb_form_q");

    public ResultPage(WebDriver driver){
        this.driver = driver;
    }

}
