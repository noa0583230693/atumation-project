package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class FinallUnemploymentPage extends BtlBasePage{
    private WebDriverWait wait;

    public FinallUnemploymentPage(WebDriver driver) {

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
    public boolean isExistSum()
    {
        try {
            WebElement avg = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"ctl00_ctl43_g_2ccdbe03_122a_4c30_928f_60300c0df306_ctl00_AvtalaWizard_StepDiv3\"]/div[3]/ul/li[1]/label")));
            WebElement day = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"ctl00_ctl43_g_2ccdbe03_122a_4c30_928f_60300c0df306_ctl00_AvtalaWizard_StepDiv3\"]/div[3]/ul/li[2]/label")));
            WebElement month = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"ctl00_ctl43_g_2ccdbe03_122a_4c30_928f_60300c0df306_ctl00_AvtalaWizard_StepDiv3\"]/div[3]/ul/li[3]/label")));
            return avg.isDisplayed()&&day.isDisplayed()&&month.isDisplayed();
        }catch (Exception e){
            return  false;
        }
    }

}
