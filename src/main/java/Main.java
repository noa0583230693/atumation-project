import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pageObjects.BasePage;
import pageObjects.BtlBasePage;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.btl.gov.il/Pages/default.aspx");
        driver.manage().window().maximize();


        BtlBasePage btl=new BtlBasePage(driver);
        btl.search("jhj");
        btl.navigateToBrunches();

//        WebElement
    }
}