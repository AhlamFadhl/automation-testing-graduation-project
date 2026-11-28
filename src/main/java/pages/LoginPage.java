package pages;

import base.BasePage;
import io.qameta.allure.Allure;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.Log;

public class LoginPage extends BasePage {

    private final By usernameInput = By.name("username");
    private final By passwordInput = By.name("password");
    private final By loginButton = By.cssSelector("button[type='submit']");
    private final By invalidCredentialsAlert =  By.cssSelector("p.oxd-alert-content-text");
    private final By usernameRequired = By.cssSelector(".oxd-form-row:nth-of-type(1) span.oxd-input-field-error-message");
    private final By passwordRequired = By.cssSelector(".oxd-form-row:nth-of-type(2) span.oxd-input-field-error-message");

    public LoginPage(WebDriver driver) {
        super(driver);
        Allure.step("Open Login Page ");
    }

    public void typeUserName(String name){
        Log.info("Enter UserName "+name);
        actions.type(usernameInput,name);
        Allure.step("Enter UserName ");
    }
    public void typePassword(String pass){
        Log.info("Enter Password "+pass);
        actions.type(passwordInput,pass);
        Allure.step("Enter Password ");
    }
    public void clickLoginButton(){
        Log.info("Click login Button");
        actions.click(loginButton);
        Allure.step("Click Login Button ");
    }
    public void  login(String name,String pass){
        typeUserName(name);
        typePassword(pass);
        clickLoginButton();
    }

    //When login Succeed redirect to Dashboard page
    public DashboardPage loginAs(String name, String pass) {
        login(name, pass);
        return new DashboardPage(driver);
    }

    public String getInvalidLoginAlert(){
       String error_msg= actions.waitForVisible(invalidCredentialsAlert).getText();
        Log.info("get message from Alert Invalid Login MSG: "+error_msg);
       return error_msg;
    }

    public String getUsernameRequiredError() {
        return actions.waitForVisible(usernameRequired).getText();
    }

    public String getPasswordRequiredError() {
        return actions.waitForVisible(passwordRequired).getText();
    }


}
