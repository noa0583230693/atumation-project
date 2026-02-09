package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class BrunchesPage extends BtlBasePage{
    public BrunchesPage(WebDriver driver) {
        super(driver);
    }

    public boolean isOnPage() {
        WebElement titleElement = driver.findElement(By.xpath("//*[text() = 'סניפים וערוצי שירות']"));
        try {
            return titleElement.isDisplayed();
        }catch (Exception e){
            return  false;
        }

    }
    public Krayot navigateKryot()
    {
        WebElement titleElement = driver.findElement(By.xpath("//*[@id=\"SnifimTabs\"]/div[1]/ul/li[19]/div/div[1]/h3/a"));
        titleElement.click();
        Krayot krayotPage=new Krayot(driver);
        return krayotPage;
    }



}
