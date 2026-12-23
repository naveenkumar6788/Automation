package Tests;

import base.BaseTest;
import dataproviders.LoginDataProvider;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTests extends BaseTest {

    private void verifySuccessfulLogin(
            String username,
            String password,
            String expectedResult) {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(username, password);
        Assert.assertEquals(expectedResult, "Success");
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"),"User should navigate to inventory page");
    }

    private void verifyInvalidLogin(
            String username,
            String password,
            String expectedResult,
            String expectedMessage) {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(username, password);
        Assert.assertEquals(expectedResult, "Failure");
        Assert.assertEquals(loginPage.getErrorMessage(),expectedMessage,"Incorrect login error message");
        Assert.assertTrue(driver.getCurrentUrl().contains("saucedemo.com"),"User should remain on login page");
    }

    @Test(dataProvider = "validLoginData",dataProviderClass = LoginDataProvider.class,description = "TC-LOGIN-001 - Verify login with valid credentials")
    public void verifyLogin(String username,String password,String expectedResult) {
        verifySuccessfulLogin(username, password, expectedResult);
    }

    @Test(
            dataProvider = "invalidLoginData",
            dataProviderClass = LoginDataProvider.class,
            description = "TC-LOGIN-002 - Verify invalid password"
    )
    public void verifyLoginWithInvalidPassword(
            String username,
            String password,
            String expectedResult,
            String expectedMessage) {
        verifyInvalidLogin(username, password, expectedResult, expectedMessage);
    }

    @Test(
            dataProvider = "emptyUsernameData",
            dataProviderClass = LoginDataProvider.class,
            description = "TC-LOGIN-003 - Verify login with empty username"
    )
    public void verifyLoginWithEmptyUsername(
            String username,
            String password,
            String expectedResult,
            String expectedMessage) {
        verifyInvalidLogin(username, password, expectedResult, expectedMessage);
    }

    @Test(
            dataProvider = "emptyPasswordData",
            dataProviderClass = LoginDataProvider.class,
            description = "TC-LOGIN-004 - Verify login with empty password"
    )
    public void verifyLoginWithEmptyPassword(
            String username,
            String password,
            String expectedResult,
            String expectedMessage) {
        verifyInvalidLogin(username, password, expectedResult, expectedMessage);
    }

    @Test(
            dataProvider = "emptyBothFieldsData",
            dataProviderClass = LoginDataProvider.class,
            description = "TC-LOGIN-005 - Verify login with empty username and password"
    )
    public void verifyLoginWithEmptyUsernameAndPassword(
            String username,
            String password,
            String expectedResult,
            String expectedMessage) {
        verifyInvalidLogin(username, password, expectedResult, expectedMessage);
    }

    @Test(
            dataProvider = "invalidUsernameData",
            dataProviderClass = LoginDataProvider.class,
            description = "TC-LOGIN-006 - Verify login with invalid username"
    )
    public void verifyLoginWithInvalidUsername(
            String username,
            String password,
            String expectedResult,
            String expectedMessage) {
        verifyInvalidLogin(username, password, expectedResult, expectedMessage);
    }

    @Test(
            dataProvider = "invalidBothCredentialsData",
            dataProviderClass = LoginDataProvider.class,
            description = "TC-LOGIN-007 - Verify login with both invalid credentials"
    )
    public void verifyLoginWithInvalidUsernameAndPassword(
            String username,
            String password,
            String expectedResult,
            String expectedMessage) {
        verifyInvalidLogin(username, password, expectedResult, expectedMessage);
    }

    @Test(
            dataProvider = "lockedOutUserData",
            dataProviderClass = LoginDataProvider.class,
            description = "TC-LOGIN-008 - Verify login with locked-out user"
    )
    public void verifyLoginWithLockedOutUser(
            String username,
            String password,
            String expectedResult,
            String expectedMessage) {
        verifyInvalidLogin(username, password, expectedResult, expectedMessage);
    }

    @Test(
            dataProvider = "problemUserData",
            dataProviderClass = LoginDataProvider.class,
            description = "TC-LOGIN-009 - Verify problem user login"
    )
    public void verifyProblemUserLogin(
            String username,
            String password,
            String expectedResult) {

        verifySuccessfulLogin(username, password, expectedResult);
    }

    @Test(
            dataProvider = "performanceGlitchUserData",
            dataProviderClass = LoginDataProvider.class,
            description = "TC-LOGIN-010 - Verify performance glitch user login"
    )
    public void verifyPerformanceGlitchUserLogin(
            String username,
            String password,
            String expectedResult) {

        verifySuccessfulLogin(username, password, expectedResult);
    }

    @Test(
            dataProvider = "errorUserData",
            dataProviderClass = LoginDataProvider.class,
            description = "TC-LOGIN-011 - Verify error user login"
    )
    public void verifyErrorUserLogin(
            String username,
            String password,
            String expectedResult) {

        verifySuccessfulLogin(username, password, expectedResult);
    }

    @Test(
            dataProvider = "visualUserData",
            dataProviderClass = LoginDataProvider.class,
            description = "TC-LOGIN-012 - Verify visual user login"
    )
    public void verifyVisualUserLogin(
            String username,
            String password,
            String expectedResult) {

        verifySuccessfulLogin(username, password, expectedResult);
    }

    @Test(dataProvider = "uppercaseUsernameData",
            dataProviderClass = LoginDataProvider.class)
    public void verifyUppercaseUsername(
            String username, String password,
            String expectedResult, String expectedMessage) {

        verifyInvalidLogin(username, password, expectedResult, expectedMessage);
    }

    @Test(dataProvider = "passwordSpacesData",
            dataProviderClass = LoginDataProvider.class)
    public void verifyPasswordWithSpaces(
            String username, String password,
            String expectedResult, String expectedMessage) {

        verifyInvalidLogin(username, password, expectedResult, expectedMessage);
    }

    @Test(dataProvider = "shortPasswordData",
            dataProviderClass = LoginDataProvider.class)
    public void verifyShortIncorrectPassword(
            String username, String password,
            String expectedResult, String expectedMessage) {

        verifyInvalidLogin(username, password, expectedResult, expectedMessage);
    }

    @Test(dataProvider = "extraCharactersPasswordData",
            dataProviderClass = LoginDataProvider.class)
    public void verifyPasswordWithExtraCharacters(
            String username, String password,
            String expectedResult, String expectedMessage) {

        verifyInvalidLogin(username, password, expectedResult, expectedMessage);
    }

    @Test(dataProvider = "numericPasswordData",
            dataProviderClass = LoginDataProvider.class)
    public void verifyNumericIncorrectPassword(
            String username, String password,
            String expectedResult, String expectedMessage) {

        verifyInvalidLogin(username, password, expectedResult, expectedMessage);
    }

    @Test(dataProvider = "usernameOnlySpacesData",
            dataProviderClass = LoginDataProvider.class)
    public void verifyUsernameWithOnlySpaces(
            String username, String password,
            String expectedResult, String expectedMessage) {

        verifyInvalidLogin(username, password, expectedResult, expectedMessage);
    }

    @Test(dataProvider = "passwordOnlySpacesData",
            dataProviderClass = LoginDataProvider.class)
    public void verifyPasswordWithOnlySpaces(
            String username, String password,
            String expectedResult, String expectedMessage) {

        verifyInvalidLogin(username, password, expectedResult, expectedMessage);
    }

    @Test(
            dataProvider = "loginAfterRefreshData",
            dataProviderClass = LoginDataProvider.class,
            description = "TC-LOGIN-020 - Verify login after page refresh"
    )
    public void verifyLoginAfterPageRefresh(
            String username,
            String password,
            String expectedResult) {
        driver.navigate().refresh();
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(username, password);
        Assert.assertEquals(expectedResult, "Success");
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"),"User should navigate to inventory page after refresh");
    }
}
