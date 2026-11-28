package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/**
 * Every Selenium action the pages need, in one place.
 * Each action waits for its element first, so pages never call driver or wait directly.
 */
public class ElementActions {

    private static final Duration TIMEOUT = Duration.ofSeconds(
            Integer.parseInt(ConfigReader.getProperty("explicit.wait"))
    );

    private final WebDriver driver;
    private final WebDriverWait wait;

    public ElementActions(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, TIMEOUT);
    }

    // ---------- element actions: wait, then act ----------

    public WebElement waitForVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public void waitForpresenceOfAllElements(By locator) {
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
    }

    public void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    public void type(By locator, String text) {
        WebElement field = waitForVisible(locator);
        field.clear();
        field.sendKeys(text);
    }


    public String getText(By locator) {
        return waitForVisible(locator).getText().trim();
    }

    // Does NOT wait: the list may be empty, so the caller decides what to wait for
    public List<String> getTexts(By locator) {
        List<WebElement> elements = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(locator)
        );
        List<String> texts = new ArrayList<>();
        for (WebElement element : driver.findElements(locator)) {
            texts.add(element.getText().trim());
        }
        return texts;
    }

    public void waitForLoadersToDisappear(By locator) {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    // Does NOT wait: 0 is a valid answer (for example, an empty cart)
    public int count(By locator) {
        return driver.findElements(locator).size();
    }

    // ---------- wait for the RESULT of an action ----------

    public boolean waitForUrlContains(String url) {
        return wait.until(ExpectedConditions.urlContains(url));
    }

    public void waitForText(By locator, String expectedText) {
        wait.until(ExpectedConditions.textToBe(locator, expectedText));
    }

    public void waitForCount(By locator, int expectedCount) {
        wait.until(ExpectedConditions.numberOfElementsToBe(locator, expectedCount));
    }


    // ---------- checks: return true/false, never throw ----------

    public boolean isDisplayed(By locator) {
        try {
            return waitForVisible(locator).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean urlContains(String fragment) {
        try {
            return wait.until(ExpectedConditions.urlContains(fragment));
        } catch (TimeoutException e) {
            return false;
        }
    }

    // ---------- browser ----------

    public String getTitle() {
        return driver.getTitle();
    }

    /**
     * Clicks a link that opens a NEW tab, reads that tab's URL, closes it,
     * and switches back to the original tab.
     */
    public String clickAndGetNewTabUrl(By link, String expectedUrlPart) {
        String originalTab = driver.getWindowHandle();
        Set<String> tabsBefore = driver.getWindowHandles();

        click(link);

        // 1. Wait until the new tab exists
        wait.until(d -> d.getWindowHandles().size() > tabsBefore.size());

        // 2. Switch to the tab that wasn't there before the click
        for (String handle : driver.getWindowHandles()) {
            if (!tabsBefore.contains(handle)) {
                driver.switchTo().window(handle);
                break;
            }
        }

        // 3. The new tab starts at about:blank and may redirect (twitter.com -> x.com),
        //    so wait for the URL we expect. If it never comes, keep the real URL:
        //    the test's assertion will fail and print it.
        try {
            wait.until(ExpectedConditions.urlContains(expectedUrlPart));
        } catch (TimeoutException e) {
            // the assertion in the test reports the wrong URL
        }
        String url = driver.getCurrentUrl();

        // 4. Close the new tab and go back, so the next step starts from the original page
        driver.close();
        driver.switchTo().window(originalTab);
        return url;
    }
}
