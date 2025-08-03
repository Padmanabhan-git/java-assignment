package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginPageTest extends BaseTest {
    private LoginPage loginPage;
    private final String URL = "https://dev-dash.janitri.in/";

    @BeforeMethod
    public void openLoginPage() {
        driver.get(URL);
        loginPage = new LoginPage(driver);
    }

    @Test
    public void testLoginButtonEnabledWhenFieldsAreEmpty() {
        Assert.assertTrue(loginPage.isLoginButtonEnabled(), "Login button should be enabled when fields are empty, as per actual UI behavior.");
    }

    @Test
    public void testPasswordMaskedbutton() {
        loginPage.enterPassword("randomPassword");
        Assert.assertTrue(loginPage.isPasswordMasked(), "Password should be masked.");
        loginPage.clickPasswordToggle();
        Assert.assertFalse(loginPage.isPasswordMasked(), "Password should be visible after clicking toggle.");
    }

    @Test
    public void testInvalidLoginShowErrorMsg() {
        loginPage.enterUserId("randomUser");
        loginPage.enterPassword("randomPassword");
        loginPage.clickLoginButton();
        Assert.assertTrue(loginPage.getErrorMsg().isDisplayed(), "Error message should be displayed for invalid login.");
        System.out.println("Error Message: " + loginPage.getErrorMessageText());
    }

    @Test
    public void testPresenceOfPageElements() {
        Assert.assertTrue(loginPage.getUserIdInput().isDisplayed(), "User ID input should be present.");
        Assert.assertTrue(loginPage.getPasswordInput().isDisplayed(), "Password input should be present.");
        Assert.assertTrue(loginPage.getLoginButton().isDisplayed(), "Login button should be present.");
        Assert.assertTrue(loginPage.getPasswordToggle().isDisplayed(), "Password toggle (eye icon) should be present.");
    }
}
