package pages;

import base.BasePage;
import io.qameta.allure.Allure;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.Log;
import utils.Urls;

import java.util.List;

public class DashboardPage extends BasePage {

    private final By linkOrange = By.partialLinkText("OrangeHRM");
   private final By sideBarMenu=By.cssSelector(".oxd-text.oxd-text--span.oxd-main-menu-item--name");
   By sideBarmenuByName(String menuName){ return By.xpath("//span[contains(@class,'oxd-main-menu-item--name') and normalize-space()='" + menuName + "']");}

  public DashboardPage(WebDriver driver){super(driver);
      Allure.step("Open Dashboard Page ");}

   public void clickSidebarMenuByName(String menuName){
       Log.info("Click Sidebar Menu :"+menuName);
       By menu=sideBarmenuByName(menuName);
       if(actions.isDisplayed(menu)) {
           actions.click(menu);
       }
    }
    public boolean isLoaded() {
        return actions.urlContains(Urls.DASHBOARD);
    }

    public PimPage goToPim() {
        actions.waitForLoadersToDisappear(formLoader);
        actions.waitForLoadersToDisappear(loadingSpinner);
        Allure.step("Click PIM item in Sidebar Menu");
        clickSidebarMenuByName("PIM");
        actions.waitForUrlContains("/pim");
        return new PimPage(driver);
    }
    public  AdminPage goToAdmin(){
        actions.waitForLoadersToDisappear(formLoader);
        actions.waitForLoadersToDisappear(loadingSpinner);
        Allure.step("Click Admin item in Sidebar Menu");
       clickSidebarMenuByName("Admin");
       return new AdminPage(driver);
    }
    public String clickLinkOrange() {
        Log.info("Click OrangeHRM link in footer");
        String newTabUrl=actions.clickAndGetNewTabUrl(linkOrange, Urls.ORANGEHRM);
        Allure.step("Switched to new tab with URL: "+newTabUrl);
        return newTabUrl;
    }

    public List<String> getSideBarMenuItems() {
        List<String> list = actions.getTexts(sideBarMenu);
        Log.info("get SideMenu Items is " + list);
        return list;
    }
}
