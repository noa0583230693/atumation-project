import com.aventstack.extentreports.ExtentTest;
import lombok.SneakyThrows;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pageObjects.*;
import report.ExtentTestManager;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static pageObjects.Enums.enumMenu.BITUACH;
import static pageObjects.Enums.enumMenu.BUDGETS;


public class BtlTest extends BtlBaseTest {
    @Test
    @DisplayName("Check birth allowance")
    public void Birthallowance() {
        ExtentTest test = ExtentTestManager.getTest();
        HomePage homePage = new HomePage(driver);
        BirthAllowancePage pageBirthAllowance = homePage.openPageBirthAllowance();
        test.info("בדיקה שדף  חישוב סכום דמי לידה ליום עלה");
        Assertions.assertTrue(pageBirthAllowance.isOnPage(), "בדיקה שדף חישוב סכום דמי לידה ליום עלה");
    }
    @Test
    @DisplayName("open brunches")
    public void Openbrunches()
    {
        ExtentTest test = ExtentTestManager.getTest();
        HomePage homePage = new HomePage(driver);
        homePage.navigateToBrunches();
        BrunchesPage OpenbrunchesPage = homePage.OpenbrunchesPage();
        test.info("בדיקה שדף  סניפים עלה");
        Assertions.assertTrue(OpenbrunchesPage.isOnPage(), "בדיקה שדף סניפים  עלה");
    }


    @Test
    @DisplayName("check krayot")
    public void CheckKrayot()
    {
        ExtentTest test = ExtentTestManager.getTest();
        HomePage homePage = new HomePage(driver);
        homePage.navigateToBrunches();
        BrunchesPage OpenbrunchesPage = homePage.OpenbrunchesPage();
        Krayot krayotPage = OpenbrunchesPage.navigateKryot();
        test.info("בדיקה פרטי קריות");
        Assertions.assertTrue(krayotPage.isDisplayKrayot(), "בדיקה פרטי קריות  ");
    }

    @SneakyThrows
    @Test
    @DisplayName("get dmey btl")
    public void checkDmey()
    {
        ExtentTest test = ExtentTestManager.getTest();
        HomePage homePage = new HomePage(driver);
        homePage.navigate(BITUACH,"דמי ביטוח לאומי");
        GetBtlPage getBtlPage = homePage.OpenGetBtlPage();
        test.info("בדיקה שדף קבלת דמי ביטוח עלה");
        Assertions.assertTrue(getBtlPage.isOnPage(), "בדיקה שדף קבלת דמי ביטוח עלה ");
        CalculatorYeshivaPage1 calculatorPage=getBtlPage.clickCalc();
        test.info("בדיקה שדף מחשבונים עלה");
        Assertions.assertTrue(calculatorPage.isOnPage(), "בדיקה שדף מחשבונים עלה");
        CalculatorYeshivaStep2 calculatorStep2=calculatorPage.insertValuesStep1();
        test.info("בדיקה שהגיע לשלב השני");
        Assertions.assertTrue(calculatorStep2.isOnNextStep(), "בדיקה שהגיע לשלב השני ");
        FinallYeshivaPage finallPage=  calculatorStep2.insertValuesStep2();
        test.info("בדיקה שהגיע לסיום");
        Assertions.assertTrue(finallPage.isOnPage(),"בדיקה שהגיע לסיום ");
        test.info("בדיקה שדמי ביטוח לאומי");
        Assertions.assertEquals("48",finallPage.getBtlAmount(),"בדיקה שדמי ביטוח לאומי שווים ל43 ");
        test.info("בדיקה שדמי ביטוח לאומי בריאות");
        Assertions.assertEquals("123.00",finallPage.getHealthAmount(),"בדיקה שדמי ביטוח לאומי בריאות  שווים 120 ");
        test.info("בדיקה שדמי ביטוח לאומי סך הכל");
        Assertions.assertEquals("171",finallPage.getTotalAmount(),"בדיקה שדמי ביטוח לאומי בריאות  שווים 171 ");


    }


    @SneakyThrows
    @Test
    @DisplayName("check Unemployment")
    public void checkUnemployment() {
        ExtentTest test = ExtentTestManager.getTest();
        HomePage homePage = new HomePage(driver);
        homePage.navigate(BUDGETS, "אבטלה");
        UnemploymentPage unemploymentPage = homePage.OpenUnemploymentPage();
        UnemploymentPage2 unemploymentPage2 = unemploymentPage.clickCalc();
        CalculatorUnemploymentPage calculatorUnemploymentPage = unemploymentPage2.clickSum();
        CalculatorUnemploymentStep2Page calculatorUnemploymentStep2Page = calculatorUnemploymentPage.insertValues();
        FinallUnemploymentPage finallUnemploymentPage = calculatorUnemploymentStep2Page.insertValues();
        test.info("בדיקה שהגיע לסיום");
        Assertions.assertTrue(finallUnemploymentPage.isOnPage(), "בדיקה שהגיע לסיום ");
        test.info("בדיקה  שהשדות מופיעי בסיכום");
        Assertions.assertTrue(finallUnemploymentPage.isExistSum(), "בדיקה שהשדות מופיעים  בסיכם ");
    }


    @ParameterizedTest(name = "בדיקת Breadcrumb של הדף: {1}")
    @CsvSource({
            "'//*[@id=\"ctl00_Topmneu_Benefits\"]/div/div[1]/div[5]/ul/li[1]/a', 'אבטלה'",
            "'//a[contains(@href, \"Disabled_Child\")]', 'ילד נכה'",
            "'//a[contains(@href, \"Childbirth_Allowance\")]', 'דמי לידה'",
            "'//a[contains(@href, \"Reserve_Service\")]', 'מילואים'",
            "'//a[contains(@href, \"Disability\")]', 'נכות כללית'"
    })
    public void testBreadcrumbsViaClick(String linkXpath, String expectedPath) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(linkXpath)));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", element);

        WebElement breadcrumb = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".breadcrumbs-item.active")));
        String actualBreadcrumb = breadcrumb.getText().trim();
        Assertions.assertEquals(expectedPath, actualBreadcrumb, "Breadcrumb לא תואם לדף שנבחר");

    }

}
