package dataproviders;
import org.testng.annotations.DataProvider;
import tools.jackson.databind.JsonNode;
import utils.DataDriven;

public class TestDataDriven {
    private static final String LOGIN_FILE = "loginData.json";
    private static final String EMPLOYEE_FILE = "employeeData.json";

    @DataProvider(name = "validCredentials")
    public static Object[][] validCredentials() {
        JsonNode user = DataDriven.getNode(LOGIN_FILE, "validUser");
        return new Object[][]{{
                user.get("userName").asText(),
                user.get("password").asText()
        }};
    }

    @DataProvider(name = "invalidCredentials")
    public static Object[][] invalidCredentials() {
        // Rename "inavlidUser" to "invalidUser" in loginData.json, or use "inavlidUser" here
        JsonNode user = DataDriven.getNode(LOGIN_FILE, "invalidUser");
        return new Object[][]{{
                user.get("userName").asText(),
                user.get("password").asText()
        }};
    }

    @DataProvider(name = "existingEmployeeData")
    public static Object[][] existingEmployeeData() {
        String name = DataDriven.getNode(EMPLOYEE_FILE, "employeeSearch")
                .get("existingEmployeeName").asText();
        return new Object[][]{{name}};
    }

    @DataProvider(name = "nonExistingEmployeeData")
    public static Object[][] nonExistingEmployeeData() {
        String name = DataDriven.getNode(EMPLOYEE_FILE, "employeeSearch")
                .get("nonExistingEmployeeName").asText();
        return new Object[][]{{name}};
    }

    @DataProvider(name = "newEmployeeData")
    public static Object[][] newEmployeeData() {
        JsonNode emp = DataDriven.getNode(EMPLOYEE_FILE, "newEmployee");
        return new Object[][]{{
                emp.get("firstName").asText(),
                emp.get("lastName").asText()
        }};
    }

    @DataProvider(name = "invalidEmployeeData")
    public static Object[][] invalidEmployeeData() {
        JsonNode emp = DataDriven.getNode(EMPLOYEE_FILE, "employeeFirstNameEmpty");
        return new Object[][]{{emp.get("lastName").asText()}};
    }

}
