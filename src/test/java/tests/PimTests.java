package tests;

import base.BaseTest;
import dataproviders.TestDataProviders;
import io.qameta.allure.*;
import model.EmployeeSearchData;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.LoginPage;
import pages.PimPage;

public class PimTests  extends BaseTest {
    PimPage pimPage;

    @BeforeMethod
    public void openPIM() {
        pimPage = new PimPage(BaseTest.getDriver());
    }

    @Test (dataProvider = "getEmployeeSearch" ,dataProviderClass = TestDataProviders.class)
    @Feature("PIM Feature")
    @Epic("Employee Epic")
    @Description("Verify searching for an existing employee in PIM Employee List returns matching records.")
    @Severity(SeverityLevel.MINOR)
    public void searchForExistingEmployee(EmployeeSearchData searchData) {
        pimPage = loginWithValidAdmin().goToPim();
        pimPage.searchEmployeeName(searchData.getExistingEmployeeName());
        Assert.assertTrue(pimPage.isEmployeeInResults(searchData.getExistingEmployeeName()), "Not found Expected Search Data (" + searchData + ") in rows of table");
    }

    @Test (dataProvider = "getEmployeeSearch" ,dataProviderClass = TestDataProviders.class)
    @Feature("PIM Feature")
    @Epic("Employee Epic")
    @Description("Verify searching for an non existing employee in PIM Employee List displays 'No Records Found'.")
    @Severity(SeverityLevel.NORMAL)
    public void searchForNonExistingEmployee(EmployeeSearchData searchData) {
        pimPage = loginWithValidAdmin().goToPim();
        pimPage.searchEmployeeName(searchData.getNonExistingEmployeeName());
        Assert.assertEquals(pimPage.getRecordsFoundTitle(),"No Records Found","No Reqcodrs Founds Message Not Display");
    }
}
