package tests;

import base.BaseTest;
import core.config.WebsiteConfiguration;
import core.utils.AllureManager;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class AuthenticationTest extends BaseTest {

    private String baseUrl;

    @Override
    public void initInstance() {
        WebsiteConfiguration config = WebsiteConfiguration.getInstance();
        baseUrl = config.baseUrl;
        page.navigate(baseUrl);
    }

    @Test(description = "Verify successful login with valid credentials")
    public void testValidLogin() {
        WebsiteConfiguration config = WebsiteConfiguration.getInstance();
        LoginPage loginPage = new LoginPage(page);

        AllureManager.step("Attempting to login", () -> {
            loginPage.login(config.user.standardUser, config.user.password);
        });

        AllureManager.step("Verifying successful login redirecting to inventory", () -> {
            Assert.assertTrue(page.url().contains("inventory.html"),
                    "Should navigate to inventory page upon valid login");
        });
    }

    @Test(description = "Verify failed login for locked out user")
    public void testLockedOutUserLogin() {
        WebsiteConfiguration config = WebsiteConfiguration.getInstance();
        LoginPage loginPage = new LoginPage(page);

        AllureManager.step("Attempting to login with locked out user", () -> {
            loginPage.login(config.user.lockedOutUser, config.user.password);
        });

        AllureManager.step("Verifying error message appears", () -> {
            String errorMessage = loginPage.getErrorMessage();
            Assert.assertTrue(errorMessage.contains("Epic sadface: Sorry, this user has been locked out."),
                    "Error message should state user is locked out");
        });
    }
}
