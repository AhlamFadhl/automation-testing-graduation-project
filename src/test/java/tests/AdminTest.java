package tests;

import base.BaseTest;
import dataproviders.TestDataProviders;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.AdminPage;
import pages.DashboardPage;
import utils.Urls;

import java.util.List;

public class AdminTest extends BaseTest {
    AdminPage adminPage;

    public void AdminTest() {
        adminPage = new AdminPage(BaseTest.getDriver());
    }

    @Test
    @Feature("Admin Feature")
    @Epic("Users Epic")
    @Description("Verify the Add User form displays User Role, Employee Name, Username, and Password fields")
    @Severity(SeverityLevel.MINOR)
    public void adminVerifyAddUserPage() {
        DashboardPage dashboardPage = loginWithValidAdmin();
        adminPage = dashboardPage.goToAdmin();
        adminPage.navigateToUsersPage();
        adminPage.clickAddUser();
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertTrue(adminPage.isEmployeeNameFieldDisplayed(), "Employee Name field should be displayed");
        softAssert.assertTrue(adminPage.isUsernameFieldDisplayed(), "Username field should be displayed");
        softAssert.assertTrue(adminPage.isPasswordFieldDisplayed(), "Password field should be displayed");
        softAssert.assertTrue(adminPage.isUserRoleFieldDisplayed(), "User Role field should be displayed");
        softAssert.assertAll();
    }

    @Test
    @Feature("UI Feature")
    @Epic("UI Epic")
    @Description("Verify footer contains 'OrangeHRM, Inc' and clicking it opens a new tab containing orangehrm.com")
    @Severity(SeverityLevel.NORMAL)
    public void verifyOrangeHRMLinkFooter() {
        DashboardPage dashboardPage = loginWithValidAdmin();
        String url = dashboardPage.clickLinkOrange();
        Assert.assertEquals(url, Urls.ORANGEHRM);
    }

    @Test(dataProvider = "getSidebarMenus", dataProviderClass = TestDataProviders.class)
    @Feature("UI Feature")
    @Epic("UI Epic")
    @Description("Verify that all required modules are listed in the left sidebar navigation menu")
    @Severity(SeverityLevel.NORMAL)
    public void verifySidebarMenuItems(List<String> menuItemsExpected) {
        DashboardPage dashboardPage = loginWithValidAdmin();
        List<String> actualMenus = dashboardPage.getSideBarMenuItems();
        SoftAssert softAssert = new SoftAssert();
        for (String expected : menuItemsExpected) {
            softAssert.assertTrue(actualMenus.contains(expected),
                    "Sidebar menu is missing expected item: " + expected + ". Found: " + actualMenus);
        }
        softAssert.assertAll();
    }

}
