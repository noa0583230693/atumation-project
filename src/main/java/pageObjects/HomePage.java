package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage extends BtlBasePage{
    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void searchFor(String text) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        search(text);
    }


    public BrunchesPage OpenbrunchesPage()
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return new BrunchesPage(driver);
    }
    public GetBtlPage OpenGetBtlPage()
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return new GetBtlPage(driver);
    }
    public UnemploymentPage OpenUnemploymentPage()
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return new UnemploymentPage(driver);
    }

}
