package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class GetBtlPage  extends BtlBasePage{
    public GetBtlPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//*[@id=\"mainContent\"]/div[1]/div[2]/span/div[2]/p[3]/a/strong")
    WebElement linkToCalc;
    public boolean isOnPage() {
        WebElement titleElement = driver.findElement(By.xpath("//*[@id=\"lbl_title\"]"));
        try {
            return titleElement.isDisplayed();
        }catch (Exception e){
            return  false;
        }
    }
    public CalculatorYeshivaPage1 clickCalc()
    {
        linkToCalc.click();
        return new CalculatorYeshivaPage1(driver);
    }




}
