package pages;

import com.microsoft.playwright.Page;
import core.base.BaseLocator;
import core.base.BasePage;

public class LoginPage extends BasePage<LoginPage.Locator> {

    public enum Locator implements BaseLocator {
        USERNAME_INPUT("#user-name"),
        PASSWORD_INPUT("#password"),
        LOGIN_BUTTON("#login-button"),
        ERROR_MESSAGE("[data-test='error']");

        public final String value;

        Locator(String value) {
            this.value = value;
        }
    }

    public LoginPage(Page page) {
        super(page);
    }

    @Override
    public void setupLocator() {
        // Enums don't require explicit setup here like standard PageFactory
    }

    public void login(String username, String password) {
        fill(Locator.USERNAME_INPUT.value, username, "Username Input");
        fill(Locator.PASSWORD_INPUT.value, password, "Password Input");
        click(Locator.LOGIN_BUTTON.value, "Login Button");
    }

    public String getErrorMessage() {
        return page.locator(Locator.ERROR_MESSAGE.value).innerText();
    }
}
