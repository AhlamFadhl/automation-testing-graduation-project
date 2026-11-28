package dataproviders;
import model.EmployeeData;
import model.EmployeeSearchData;
import model.UserData;
import org.testng.annotations.DataProvider;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.JsonNode;
import utils.DataDriven;

import java.util.ArrayList;
import java.util.List;

import static utils.DataDriven.*;

public class TestDataProviders {

    private static final String LOGIN_PATH = "testData/loginData.json";
    private static final String EMPLOYEE_PATH = "testData/employeeData.json";
    private static final String SIDEBAR_PATH = "testData/sidebarMenus.json";

    @DataProvider(name = "getValidUser")
    public static Object[][] getValidUser() {
        UserData user = readObject(LOGIN_PATH, "validUser", UserData.class);
        return new Object[][]{{user}};
    }

    @DataProvider(name = "getInvalidUser")
    public static Object[][] getInvalidUser() {
        // Matches "inavlidUser" in loginData.json; change to "invalidUser" if you fix the typo
        UserData user = readObject(LOGIN_PATH, "inavlidUser", UserData.class);
        return new Object[][]{{user}};
    }

    @DataProvider(name = "getEmployeeSearch")
    public static Object[][] getEmployeeSearch() {
        EmployeeSearchData searchData = readObject(EMPLOYEE_PATH, "employeeSearch", EmployeeSearchData.class);
        return new Object[][]{{searchData}};
    }

    @DataProvider(name = "getNewEmployee")
    public static Object[][] getNewEmployee() {
        EmployeeData employee = readObject(EMPLOYEE_PATH, "newEmployee", EmployeeData.class);
        return new Object[][]{{employee}};
    }

    @DataProvider(name = "getEmployeeFirstNameEmpty")
    public static Object[][] getEmployeeFirstNameEmpty() {
        EmployeeData employee = readObject(EMPLOYEE_PATH, "employeeFirstNameEmpty", EmployeeData.class);
        return new Object[][]{{employee}};
    }

    @DataProvider(name = "getSidebarMenus")
    public static Object[][] getSidebarMenus() {
        JsonNode node = readTree(SIDEBAR_PATH).get("expectedSidebarMenus");
        List<String> menus = new ArrayList<>();
        for (JsonNode item : node) {
            menus.add(item.asString());
        }

        return new Object[][]{{menus}};
    }

    // Direct helper for BaseTest
    public static UserData getDefaultAdmin() {
        return readObject(LOGIN_PATH, "validUser", UserData.class);
    }

}
