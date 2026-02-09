package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class Krayot extends BasePage{
    public Krayot(WebDriver driver) {
        super(driver);
    }

    public boolean isDisplayKrayot() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // או הזמן הרצוי

        try {
            WebElement address = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"ctl00_PlaceHolderMain_Td_openerRightSide\"]/ul/li[1]/div[1]/label")));
            WebElement getPeople = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"ctl00_PlaceHolderMain_Td_openerRightSide\"]/ul/li[2]/div[1]/label")));
            WebElement cellphone = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"ctl00_PlaceHolderMain_Td_openerRightSide\"]/ul/li[3]/div[1]/label")));

            return address.isDisplayed() && getPeople.isDisplayed() && cellphone.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
