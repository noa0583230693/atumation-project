package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CalculatorUnemploymentStep2Page extends BtlBasePage {
    private WebDriverWait wait;

    public CalculatorUnemploymentStep2Page(WebDriver driver) {

        super(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // השורה להוספה
        PageFactory.initElements(driver, this);

    }
    public FinallUnemploymentPage insertValues()
    {
        WebElement firstSalary = wait.until(ExpectedConditions.elementToBeClickable(By.id("ctl00_ctl43_g_2ccdbe03_122a_4c30_928f_60300c0df306_ctl00_AvtalaWizard_IncomeGrid_ctl02_Txt_Sallary")));
        firstSalary.sendKeys("20000");
        WebElement secondSalary = wait.until(ExpectedConditions.elementToBeClickable(By.id("ctl00_ctl43_g_2ccdbe03_122a_4c30_928f_60300c0df306_ctl00_AvtalaWizard_IncomeGrid_ctl03_Txt_Sallary")));
        secondSalary.sendKeys("30000");
        WebElement thirdSalary = wait.until(ExpectedConditions.elementToBeClickable(By.id("ctl00_ctl43_g_2ccdbe03_122a_4c30_928f_60300c0df306_ctl00_AvtalaWizard_IncomeGrid_ctl04_Txt_Sallary")));
        thirdSalary.sendKeys("40000");
        WebElement forthSalary = wait.until(ExpectedConditions.elementToBeClickable(By.id("ctl00_ctl43_g_2ccdbe03_122a_4c30_928f_60300c0df306_ctl00_AvtalaWizard_IncomeGrid_ctl05_Txt_Sallary")));
        forthSalary.sendKeys("50000");
        WebElement fivethSalary = wait.until(ExpectedConditions.elementToBeClickable(By.id("ctl00_ctl43_g_2ccdbe03_122a_4c30_928f_60300c0df306_ctl00_AvtalaWizard_IncomeGrid_ctl06_Txt_Sallary")));
        fivethSalary.sendKeys("60000");
        WebElement sixthSalary = wait.until(ExpectedConditions.elementToBeClickable(By.id("ctl00_ctl43_g_2ccdbe03_122a_4c30_928f_60300c0df306_ctl00_AvtalaWizard_IncomeGrid_ctl07_Txt_Sallary")));
        sixthSalary.sendKeys("70000");
        WebElement continue1=wait.until(ExpectedConditions.elementToBeClickable(By.id("ctl00_ctl43_g_2ccdbe03_122a_4c30_928f_60300c0df306_ctl00_AvtalaWizard_StepNavigationTemplateContainerID_StepNextButton")));
        continue1.click();
        return new FinallUnemploymentPage(driver);
    }
}
