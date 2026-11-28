
package base;

import dataproviders.TestDataProviders;
import model.UserData;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.support.ThreadGuard;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import pages.DashboardPage;
import pages.LoginPage;
import utils.ConfigReader;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class BaseTest {

    protected static final String BASE_URL = ConfigReader.getProperty("base.url");

    protected static final ThreadLocal<WebDriver> driverThreadLocal =
            new ThreadLocal<>();

    public static WebDriver getDriver() {
        return driverThreadLocal.get();
    }

    @BeforeMethod
    public void startBrowser() {

        WebDriver driver = new ChromeDriver(chromeOptions());

        driver = ThreadGuard.protect(driver);
        driverThreadLocal.set(driver);

        try {
            driver.manage().window().maximize();

            driver.manage().timeouts()
                    .pageLoadTimeout(Duration.ofSeconds(90));

            driver.get(BASE_URL);

        } catch (Exception e) {
            try {
                driver.quit();
            } finally {
                driverThreadLocal.remove();
            }
            throw e;
        }
    }

    @AfterMethod(alwaysRun = true)
    public void quitBrowser() {

        WebDriver driver = getDriver();

        try {
            if (driver != null) {
                driver.quit();
            }
        } finally {
            driverThreadLocal.remove();
        }
    }

    public DashboardPage loginWithValidAdmin() {
        UserData userData = TestDataProviders.getDefaultAdmin();

        return new LoginPage(getDriver())
                .loginAs(userData.getUserName(), userData.getPassword());
    }

    private ChromeOptions chromeOptions() {

        Map<String, Object> prefs = new HashMap<>();

        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);

        ChromeOptions options = new ChromeOptions();

        options.setExperimentalOption("prefs", prefs);
        options.addArguments("--incognito");

        options.setPageLoadStrategy(PageLoadStrategy.EAGER);

        return options;
    }
}
