package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CalculatorYeshivaStep2 extends BtlBasePage{
    @FindBy(css = "[id*='rdb_GetNechut_1']")
    WebElement GetNo;
    @FindBy(id="ctl00_ctl43_g_642b1586_5c41_436a_a04c_e3b5ba94ba69_ctl00_InsuranceNotSachirWizard_StepNavigationTemplateContainerID_StepNextButton")
    WebElement Continue2;
    private WebDriverWait wait;
    public CalculatorYeshivaStep2(WebDriver driver) {
        super(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // השורה להוספה
        PageFactory.initElements(driver, this);
    }

    public boolean isOnNextStep() {
        WebElement titleElement = driver.findElement(By.xpath("//*[@id=\"header\"]"));
        try {
            return titleElement.isDisplayed();
        }catch (Exception e){
            return  false;
        }
    }
    public FinallYeshivaPage insertValuesStep2() {
        WebElement radioNo = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("[id*='rdb_GetNechut_1']")));
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", radioNo);
        WebElement nextBtn = wait.until(ExpectedConditions.elementToBeClickable(Continue2));
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", nextBtn);
        return new FinallYeshivaPage(driver);
    }
}
