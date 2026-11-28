package pages;

import base.BasePage;
import io.qameta.allure.Allure;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.Log;
import utils.Urls;

import java.util.List;
import java.util.stream.Collectors;

public class PimPage extends BasePage {

    private final By employeeListTab = By.linkText("Employee List");
    private final By addEmployeeTab = By.linkText("Add Employee");
    private final By employeeNameSearchInput = By.xpath("//label[normalize-space()='Employee Name']/ancestor::div[contains(@class,'oxd-input-group')]//input");
    private final By searchButton = By.cssSelector("button[type='submit']");
    private final By tableRows = By.cssSelector("div.oxd-table-body div.oxd-table-card");
    private final By noRecordsFound = By.cssSelector("div.orangehrm-horizontal-padding.orangehrm-vertical-padding > span.oxd-text--span");

    public PimPage(WebDriver driver) {
        super(driver);
        Allure.step("Open PIM Page ");
    }

    public PimPage openEmployeeList() {
        Allure.step("Click Employee List Menu");
        actions.click(employeeListTab);
        actions.waitForUrlContains(Urls.EMPLOYEE_LIST);
        actions.waitForLoadersToDisappear(formLoader);
        return this;
    }

    public AddEmployeePage openAddEmployee() {
        actions.waitForLoadersToDisappear(formLoader);
        actions.waitForLoadersToDisappear(loadingSpinner);
        Allure.step("Click Add Employee Menu");
        actions.click(addEmployeeTab);
        actions.waitForUrlContains(Urls.ADD_EMPLOYEE);
        return new AddEmployeePage(driver);
    }

    public void enterEmployeeName(String employeeName) {
        Log.info("Enter in Employee Name text is "+employeeName);
        Allure.step("Enter Employee Name To Search");
        actions.type(employeeNameSearchInput, employeeName);
    }

    public void searchEmployeeName(String employeeName) {
        enterEmployeeName(employeeName);
        Log.info("Searching for employee "+employeeName);
        Allure.step("Click Search Button");
        actions.click(searchButton);
        actions.waitForLoadersToDisappear(loadingSpinner);
    }

    public boolean isEmployeeInResults(String expectedName) {
        actions.waitForpresenceOfAllElements(tableRows);
        List<WebElement> rows = driver.findElements(tableRows);
        List<String> rowTexts = rows.stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
        Log.info("Search result rows: "+rowTexts);

        return rowTexts.stream().anyMatch(text -> text.contains(expectedName));
    }

    public String getRecordsFoundTitle() {
        String text = actions.waitForVisible(noRecordsFound).getText();
        Log.info("Records Found displayed: "+text);
        return text;
    }
}
