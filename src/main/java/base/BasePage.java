package base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.ElementActions;

/**
 * Parent of every page. Gives each page:
 *  - driver:  only to create the next page object
 *  - actions: every click / type / read goes through it
 */
public abstract class BasePage {

    protected final WebDriver driver;
    protected final ElementActions actions;
    protected final By loadingSpinner = By.cssSelector(".oxd-loading-spinner");
    protected final By formLoader = By.cssSelector(".oxd-form-loader");

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.actions = new ElementActions(driver);
    }

}
