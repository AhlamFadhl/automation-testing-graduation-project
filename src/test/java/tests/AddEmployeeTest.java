package tests;

import base.BaseTest;
import dataproviders.TestDataProviders;
import io.qameta.allure.*;
import model.EmployeeData;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.AddEmployeePage;
import pages.PimPage;

public class AddEmployeeTest extends BaseTest {

    AddEmployeePage addEmployeePage;


    public void AddEmployeeTest() {
        addEmployeePage = new AddEmployeePage(BaseTest.getDriver());
    }

    @Test
    @Feature("Add Employee Feature")
    @Epic("Employee Epic")
    @Description("Verify clicking Add Employee opens /pim/addEmployee with First Name and Last Name inputs")
    @Severity(SeverityLevel.NORMAL)
    public void OpenAddEmployee(){
        addEmployeePage = loginWithValidAdmin().goToPim().openAddEmployee();
        SoftAssert softAssert =new SoftAssert();
        softAssert.assertTrue(addEmployeePage.isLoaded()," URL Not contains /pim/addEmployee");
        softAssert.assertTrue(addEmployeePage.isFirsNameDisplyed(),"First Name fields is NOT displayed");
        softAssert.assertTrue(addEmployeePage.isLastNameDisplyed(),"Last Name fields is NOT displayed");
        softAssert.assertAll();
    }

    @Test (dataProvider = "getEmployeeFirstNameEmpty" ,dataProviderClass = TestDataProviders.class)
    @Feature("Add Employee Feature")
    @Epic("Employee Epic")
    @Description("Verify submitting Add Employee with empty First Name shows 'Required' error")
    @Severity(SeverityLevel.NORMAL)
    public void  addEmployeeWithFirstNameFieldEmpty(EmployeeData emp){
        addEmployeePage=loginWithValidAdmin().goToPim().openAddEmployee();
        addEmployeePage.addNewEmployee(emp.getFirstName(),emp.getLastName());
        Assert.assertTrue(addEmployeePage.isRequiredFirstNameVisible().contains("Required"),"Reqired error Not Display under FirstName Field");
    }

    @Test (dataProvider = "getNewEmployee" ,dataProviderClass = TestDataProviders.class)
    @Feature("Add Employee Feature")
    @Epic("Employee Epic")
    @Description("Create a new employee, verify Personal Details opens, then find the employee in Employee List")
    @Severity(SeverityLevel.NORMAL)
    public void addNewEmployeeSuccessfully(EmployeeData emp){
        String uniqueLastName = emp.getLastName() + (System.currentTimeMillis() % 10000);
        PimPage  pimPage=loginWithValidAdmin().goToPim();
        addEmployeePage=pimPage.openAddEmployee();
        addEmployeePage.addNewEmployee(emp.getFirstName(),uniqueLastName);
        Assert.assertTrue(addEmployeePage.isPersonalDataDisplay(),"Personal Details page Not opens After Saving New Employee");
        pimPage.openEmployeeList().searchEmployeeName(emp.getFirstName()+" "+uniqueLastName);
        Assert.assertFalse(pimPage.getRecordsFoundTitle().contains("No Records Found"),"NoRecordsFound Display when search for new employee ["+emp.getFirstName()+" "+uniqueLastName+"] in table");
    }

}
