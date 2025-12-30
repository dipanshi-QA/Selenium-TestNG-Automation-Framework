package tests;


import org.testng.Assert;
import org.testng.annotations.Test;


import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void verifyValidLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("tomsmith", "SuperSecretPassword!");
        Assert.assertTrue(loginPage.isLoginSuccessful(),
                "Login should succeed with valid credentials");
    }

    @Test
    public void verifyInvalidLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("invalidUser", "invalidPass");
        Assert.assertTrue(loginPage.isLoginFailed(),
                "Login should fail with invalid credentials");
    }
}
