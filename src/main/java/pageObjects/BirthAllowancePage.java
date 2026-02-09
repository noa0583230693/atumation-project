package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class BirthAllowancePage extends BasePage{



    public BirthAllowancePage(WebDriver driver) {
        super(driver);
    }

    public boolean isOnPage() {
        WebElement titleElement = driver.findElement(By.xpath("//*[text() = 'חישוב סכום דמי לידה ליום']"));
        try {
            return titleElement.isDisplayed();
        }catch (Exception e){
            return  false;
        }

    }
}
