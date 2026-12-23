package dataproviders;

import org.testng.annotations.DataProvider;
import utilities.TestData;
import java.util.ArrayList;
import java.util.List;

public class LoginDataProvider {
    @DataProvider(name = "validLoginData")
    public static Object[][] getValidLoginData() {
        return getData("TC-LOGIN-001", false);
    }

    @DataProvider(name = "invalidLoginData")
    public static Object[][] getInvalidLoginData() {
        return getData("TC-LOGIN-002", true);
    }

    @DataProvider(name = "emptyUsernameData")
    public static Object[][] getEmptyUsernameData() {
        return getData("TC-LOGIN-003", true);
    }

    @DataProvider(name = "emptyPasswordData")
    public static Object[][] getEmptyPasswordData() {
        return getData("TC-LOGIN-004", true);
    }

    @DataProvider(name = "emptyBothFieldsData")
    public static Object[][] getEmptyBothFieldsData() {
        return getData("TC-LOGIN-005", true);
    }

    @DataProvider(name = "invalidUsernameData")
    public static Object[][] getInvalidUsernameData() {
        return getData("TC-LOGIN-006", true);
    }

    @DataProvider(name = "invalidBothCredentialsData")
    public static Object[][] getInvalidBothCredentialsData() {
        return getData("TC-LOGIN-007", true);
    }

    @DataProvider(name = "lockedOutUserData")
    public static Object[][] getLockedOutUserData() {
        return getData("TC-LOGIN-008", true);
    }

    @DataProvider(name = "problemUserData")
    public static Object[][] getProblemUserData() {
        return getData("TC-LOGIN-009", false);
    }

    @DataProvider(name = "performanceGlitchUserData")
    public static Object[][] getPerformanceGlitchUserData() {
        return getData("TC-LOGIN-010", false);
    }

    @DataProvider(name = "errorUserData")
    public static Object[][] getErrorUserData() {
        return getData("TC-LOGIN-011", false);
    }

    @DataProvider(name = "visualUserData")
    public static Object[][] getVisualUserData() {
        return getData("TC-LOGIN-012", false);
    }

    @DataProvider(name = "uppercaseUsernameData")
    public static Object[][] getUppercaseUsernameData() {
        return getData("TC-LOGIN-013", true);
    }

    @DataProvider(name = "passwordSpacesData")
    public static Object[][] getPasswordSpacesData() {
        return getData("TC-LOGIN-014", true);
    }

    @DataProvider(name = "shortPasswordData")
    public static Object[][] getShortPasswordData() {
        return getData("TC-LOGIN-015", true);
    }

    @DataProvider(name = "extraCharactersPasswordData")
    public static Object[][] getExtraCharactersPasswordData() {
        return getData("TC-LOGIN-016", true);
    }

    @DataProvider(name = "numericPasswordData")
    public static Object[][] getNumericPasswordData() {
        return getData("TC-LOGIN-017", true);
    }

    @DataProvider(name = "usernameOnlySpacesData")
    public static Object[][] getUsernameOnlySpacesData() {
        return getData("TC-LOGIN-018", true);
    }

    @DataProvider(name = "passwordOnlySpacesData")
    public static Object[][] getPasswordOnlySpacesData() {
        return getData("TC-LOGIN-019", true);
    }

    @DataProvider(name = "loginAfterRefreshData")
    public static Object[][] getLoginAfterRefreshData() {
        return getData("TC-LOGIN-020", false);
    }

    private static Object[][] getData(String testCaseId,boolean includeMessage) {

        List<String[]> records = TestData.readCsv("testdata/saucedemo_testdata.csv");
        List<Object[]> data = new ArrayList<>();
        for (int i = 1; i < records.size(); i++) {
            String[] row = records.get(i);
            if (row[0].equalsIgnoreCase(testCaseId)) {
                if (includeMessage) {
                    data.add(new Object[]{row[2], row[3], row[4], row[5]});
                } else {
                    data.add(new Object[]{row[2], row[3], row[4]});
                }
            }
        }
        if (data.isEmpty()){
            throw new RuntimeException("No test data found for " + testCaseId);
        }
        return data.toArray(new Object[0][]);
    }
}
