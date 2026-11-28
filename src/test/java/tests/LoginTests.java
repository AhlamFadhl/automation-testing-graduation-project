package tests;

import base.BaseTest;
import dataproviders.TestDataProviders;
import io.qameta.allure.*;
import model.UserData;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.DashboardPage;
import pages.LoginPage;



//@Listeners(listeners.TestListener.class)
public class LoginTests extends BaseTest {

    LoginPage loginPage;
    @BeforeMethod
    public void openLoginPage() {
        loginPage = new LoginPage(BaseTest.getDriver());
    }

    @Step("")
    @Test (dataProvider = "getValidUser" ,dataProviderClass = TestDataProviders.class)
    @Feature("Login Feature")
    @Epic("Authentication Epic")
    @Description("Verify that a user can log in with valid credentials and lands on the Dashboard.")
    @Severity(SeverityLevel.CRITICAL)
    public void getValidUser(UserData user) {
        DashboardPage dashboardPage = loginPage.loginAs(user.getUserName(), user.getPassword());
        Assert.assertTrue(dashboardPage.isLoaded());
    }

    @Test (dataProvider = "getInvalidUser" ,dataProviderClass = TestDataProviders.class)
    @Feature("Login Feature")
    @Epic("Authentication Epic")
    @Description("Verify that logging in with invalid credentials shows 'Invalid credentials'.")
    @Severity(SeverityLevel.CRITICAL)
    public void invalidLogin(UserData user) {
        loginPage.login(user.getUserName(), user.getPassword());
        Assert.assertTrue(loginPage.getInvalidLoginAlert().contains("Invalid credentials"));
    }

    @Test
    @Feature("Login Feature")
    @Epic("Authentication Epic")
    @Description("Verify that submitting empty login fields displays 'Required' under both inputs.")
    @Severity(SeverityLevel.NORMAL)
    public void empltyFieldsLogin() {
        loginPage.login("", "");
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertTrue(loginPage.getUsernameRequiredError().contains("Required"),"Error Message Required for UserName not display");
        softAssert.assertTrue(loginPage.getPasswordRequiredError().contains("Required"),"Error Message Required for Password not display");
    softAssert.assertAll();
    }
}
