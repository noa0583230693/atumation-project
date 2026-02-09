package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Random;

public class CalculatorYeshivaPage1 extends BtlBasePage{
    private WebDriverWait wait;

    public CalculatorYeshivaPage1(WebDriver driver) {

        super(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // השורה להוספה
        PageFactory.initElements(driver, this);

    }
    @FindBy(id="ctl00_ctl43_g_642b1586_5c41_436a_a04c_e3b5ba94ba69_ctl00_InsuranceNotSachirWizard_rdb_employeType_2_lbl")
    WebElement Yeshiva;
    @FindBy(id="ctl00_ctl43_g_642b1586_5c41_436a_a04c_e3b5ba94ba69_ctl00_InsuranceNotSachirWizard_rdb_Gender_0_lbl")
    WebElement Gender;
    @FindBy(id="ctl00_ctl43_g_642b1586_5c41_436a_a04c_e3b5ba94ba69_ctl00_InsuranceNotSachirWizard_DynDatePicker_BirthDate_Date")
    WebElement BirthDate;
    @FindBy(id="ctl00_ctl43_g_642b1586_5c41_436a_a04c_e3b5ba94ba69_ctl00_InsuranceNotSachirWizard_StartNavigationTemplateContainerID_StartNextButton")
    WebElement Continue;


    public boolean isOnPage() {
        WebElement titleElement = driver.findElement(By.xpath("//*[@id=\"mainContent\"]/div[1]/h1"));
        try {
            return titleElement.isDisplayed();
        }catch (Exception e){
            return  false;
        }

    }
    public CalculatorYeshivaStep2 insertValuesStep1()
    {
        Yeshiva.click();
        Gender.click();
        LocalDate today = LocalDate.now();
        LocalDate minDate = today.minusYears(70);
        LocalDate maxDate = today.minusYears(18);
        long daysBetween = ChronoUnit.DAYS.between(minDate, maxDate);
        Random random = new Random();
        long randomDays = random.nextInt((int) daysBetween + 1);
        LocalDate randomDate = minDate.plusDays(randomDays);
        String formattedDate = randomDate.format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        System.out.println("The date being sent is: " + formattedDate);
        BirthDate.clear();
        BirthDate.sendKeys(formattedDate);
        wait.until(ExpectedConditions.elementToBeClickable(Continue)).click();
        return  new CalculatorYeshivaStep2(driver);
    }



}
