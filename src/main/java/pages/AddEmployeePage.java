package pages;

import base.BasePage;
import io.qameta.allure.Allure;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.Log;
import utils.Urls;

public class AddEmployeePage extends BasePage {

    private final By firstNameInput = By.name("firstName");
    private final By lastNameInput = By.name("lastName");
    private final By saveButton = By.cssSelector("button[type='submit']");
    private final By requiredFirstName= By.cssSelector("div.--name-grouped-field > div.oxd-input-group.oxd-input-field-bottom-space:nth-of-type(1) > span");

    public AddEmployeePage(WebDriver driver){super(driver);
        Allure.step("Open Add Employee Page ");}

    public boolean isLoaded() {
        return actions.urlContains(Urls.ADD_EMPLOYEE);
    }
    public  void   enterFirstName(String name){
        Allure.step("Enter First Name of New Employee");
        actions.type(firstNameInput,name);
        Log.info("enter First Name of Employee : "+name);
    }

    public  void   enterLastName(String name){
        Allure.step("Enter Last Name of New Employee");
        actions.type(lastNameInput,name);
        Log.info("enter Last Name of Employee : "+name);
    }
    public boolean isFirsNameDisplyed(){
        return actions.isDisplayed(firstNameInput);
    }

    public boolean isLastNameDisplyed(){
        return actions.isDisplayed(lastNameInput);
    }

    public void clickSaveButton(){
        Allure.step("Click Save Button");
        Log.info("Click Save Button to Add new Employee");
        actions.click(saveButton);
    }


    public void addNewEmployee(String firstName,String lastName){
        enterFirstName(firstName);
        enterLastName(lastName);
        clickSaveButton();
    }
    public String isRequiredFirstNameVisible(){
       String error= actions.waitForVisible(requiredFirstName).getText();
       Log.info("Error in Field First Name that Empty '"+error+"'");
       return error;
    }

    public boolean isPersonalDataDisplay() {
        actions.waitForUrlContains(Urls.PERSONAL_DETAILS);
        boolean isurl = actions.urlContains(Urls.PERSONAL_DETAILS);
        Log.info("Open Page Personal Data with Url:" + Urls.PERSONAL_DETAILS);
        return isurl;
    }

}
