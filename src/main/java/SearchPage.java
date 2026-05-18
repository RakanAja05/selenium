import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SearchPage {
    private WebDriver driver;

    By searchBar = By.id("sb_form_q");

    public SearchPage(WebDriver driver){
        this.driver = driver;

    }


    public void searching(String x){
        WebElement element = driver.findElement(searchBar);

        element.sendKeys(x);
        element.submit();
    }
}
