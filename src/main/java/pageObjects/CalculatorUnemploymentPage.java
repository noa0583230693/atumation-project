package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CalculatorUnemploymentPage extends BtlBasePage{
    private WebDriverWait wait;

    public CalculatorUnemploymentPage(WebDriver driver) {

        super(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // השורה להוספה
        PageFactory.initElements(driver, this);
    }
    public CalculatorUnemploymentStep2Page insertValues()
    {
        String formattedDate = java.time.LocalDate.now().minusMonths(1)
                .format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        WebElement dateField = wait.until(ExpectedConditions.elementToBeClickable(By.id("ctl00_ctl43_g_2ccdbe03_122a_4c30_928f_60300c0df306_ctl00_AvtalaWizard_DynDatePicker_PiturimDate_Date")));
        dateField.clear();
        dateField.sendKeys(formattedDate);
        dateField.sendKeys(org.openqa.selenium.Keys.TAB);
        WebElement ageField = wait.until(ExpectedConditions.elementToBeClickable(By.id("ctl00_ctl43_g_2ccdbe03_122a_4c30_928f_60300c0df306_ctl00_AvtalaWizard_rdb_age_1")));
        ageField.click();
        WebElement continue1 = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("ctl00_ctl43_g_2ccdbe03_122a_4c30_928f_60300c0df306_ctl00_AvtalaWizard_StartNavigationTemplateContainerID_StartNextButton")));
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", continue1);
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", continue1);
        return new CalculatorUnemploymentStep2Page(driver);
    }

}
