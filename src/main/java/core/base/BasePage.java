package core.base;

import com.microsoft.playwright.Page;
import core.utils.AllureManager;

/**
 * Base Page Object representing common behaviors
 * 
 * @author Firnan Sholihuda
 */
public abstract class BasePage<L extends BaseLocator> {
    protected Page page;
    protected L mLocator;

    public abstract void setupLocator();

    protected BasePage(Page page) {
        this.page = page;
        setupLocator();
    }

    /**
     * Common action wrapper with Allure step logging
     */
    protected void click(String selector, String elementDescription) {
        AllureManager.step("Clicking on " + elementDescription, () -> {
            page.locator(selector).click();
        });
    }

    protected void fill(String selector, String value, String elementDescription) {
        AllureManager.step("Typing '" + value + "' into " + elementDescription, () -> {
            page.locator(selector).fill(value);
        });
    }
}
