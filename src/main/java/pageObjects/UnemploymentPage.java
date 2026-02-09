package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class UnemploymentPage extends BtlBasePage{
    private WebDriverWait wait;
    @FindBy(xpath = "//*[@id=\"mainContent\"]/div[1]/div[2]/span/div[2]/div[4]/a/strong")
    WebElement linkToCalc;

    public UnemploymentPage(WebDriver driver)
    {
        super(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // השורה להוספה
        PageFactory.initElements(driver, this);
    }
    public UnemploymentPage2 clickCalc()
    {
        linkToCalc.click();
        return new UnemploymentPage2(driver);
    }



}
