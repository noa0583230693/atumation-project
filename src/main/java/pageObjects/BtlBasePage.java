package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import pageObjects.Enums.enumMenu;

public class BtlBasePage extends BasePage {

    public BtlBasePage(WebDriver driver) {
        super(driver);
    }
    @FindBy(id = "TopQuestions")
    WebElement searchContent;
    @FindBy(id="ctl00_SiteHeader_reserve_btnSearch")
    WebElement searchBtn;
    @FindBy(id = "ctl00_Topmneu_BranchesHyperLink")
    WebElement brunches;
   public void navigate(enumMenu menuItem, String subMenuItem)
  {
    driver.findElement(By.id(menuItem.getMainMenuItem())).click();
    driver.findElement(By.linkText(subMenuItem)).click();

  }
   public void search(String content)
   {
       searchContent.sendKeys(content);
       searchBtn.click();
   }
   public BrunchesPage navigateToBrunches()
   {
       brunches.click();
       return new BrunchesPage(driver);
   }

}
