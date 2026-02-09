package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class FinallYeshivaPage extends BtlBasePage{


    private WebDriverWait wait;
    public FinallYeshivaPage(WebDriver driver) {
        super(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // השורה להוספה
        PageFactory.initElements(driver, this);
    }
    public boolean isOnPage() {
        WebElement titleElement = driver.findElement(By.xpath("//*[@id=\"header\"]"));
        try {
            return titleElement.isDisplayed();
        }catch (Exception e){
            return  false;
        }
    }
    public String getBtlAmount() {
        WebElement dmyBtl = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[contains(@id, 'div_Result')]//ul/li[1]/strong")));
        return dmyBtl.getText();

    }

    public String getHealthAmount() {
        WebElement dmyHelth = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[contains(@id, 'div_Result')]//ul/li[2]/strong")));
        return dmyHelth.getText();
    }

    public String getTotalAmount() {
        WebElement dmyFinall = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[contains(@id, 'div_Result')]//ul/li[3]/strong")));
        return  dmyFinall.getText();
    }





}
