package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class UnemploymentPage2 extends BtlBasePage{
    private WebDriverWait wait;
    @FindBy(xpath = "//*[@id=\"ctl00_PlaceHolderMain_SiteNodesControl_ChildrensDiv\"]/ul/li[2]/a")
    WebElement calcSumUnemployment;

    public UnemploymentPage2(WebDriver driver) {

        super(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // השורה להוספה
        PageFactory.initElements(driver, this);
    }
    public CalculatorUnemploymentPage clickSum()
    {
        calcSumUnemployment.click();
        return new CalculatorUnemploymentPage(driver);
    }
}
