package tests;

import base.BaseTest;
import pages.DashboardPage;

public class AdminAndUiTests  extends BaseTest {
    DashboardPage dashboardPage;
    public void AdminAndUiTests() {
        dashboardPage = new DashboardPage(driver);
    }

    public  void adminVerifyAddUserPage(){
      dashboardPage=  loginWithValidAdmin();
      dashboardPage.clickSidebarMenuByName("Admin");
    }
}
