package pages;

import base.BasePage;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.Log;
import utils.Urls;

public class AdminPage extends BasePage {
    private final By userManagementDropdown = By.cssSelector("nav.oxd-topbar-body-nav > ul > li:first-child span.oxd-topbar-body-nav-tab-item");
    private final By usersMenuItem = By.cssSelector("ul.oxd-dropdown-menu a.oxd-topbar-body-nav-tab-link");
    private final By addButton = By.cssSelector(".orangehrm-header-container button.oxd-button--secondary");

    private final By userRoleField = By.cssSelector(".oxd-form-row:nth-of-type(1) .oxd-grid-item:nth-child(1) .oxd-select-text");
    private final By employeeNameField = By.cssSelector(".oxd-autocomplete-text-input input");
    private final By usernameField = By.cssSelector(".oxd-form-row:nth-of-type(1) .oxd-grid-item:nth-child(4) input");
    private final By passwordField = By.cssSelector(".oxd-form-row:nth-of-type(2) .oxd-grid-item:nth-child(1) input[type='password']");
    public AdminPage(WebDriver driver){super(driver);
        Allure.step("Open Admin Page ");}

    public AdminPage navigateToUsersPage(){
        Log.info("Click UserManagemet > Users to open Users Page");
        Allure.step("Click User Management");
        actions.click(userManagementDropdown);
        Allure.step("Click Users in Dropdown");
        actions.click(usersMenuItem);
        actions.waitForUrlContains(Urls.VIEW_USERS_ADMIN);
        return this;
    }

    public void clickAddUser(){
        Log.info("Click Add in Users Page");
        Allure.step("Click Add Button");
        actions.click(addButton);
        actions.waitForUrlContains(Urls.SAVE_USER_ADMIN);
    }
    public boolean isUserRoleFieldDisplayed() {
        return actions.isDisplayed(userRoleField);
    }

    public boolean isEmployeeNameFieldDisplayed() {
        return actions.isDisplayed(employeeNameField);
    }

    public boolean isUsernameFieldDisplayed() {
        return actions.isDisplayed(usernameField);
    }

    public boolean isPasswordFieldDisplayed() {
        return actions.isDisplayed(passwordField);
    }
}
