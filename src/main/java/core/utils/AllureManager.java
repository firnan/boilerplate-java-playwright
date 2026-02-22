package core.utils;

import io.qameta.allure.Allure;
import io.qameta.allure.Attachment;
import com.microsoft.playwright.Page;
import java.io.ByteArrayInputStream;

public class AllureManager {

    /**
     * Attach screenshot from Playwright Page
     */
    public static void attachScreenshot(String name, Page page) {
        if (page != null) {
            try {
                byte[] screenshot = page.screenshot();
                Allure.addAttachment(name, "image/png", new ByteArrayInputStream(screenshot), "png");
                System.out.println("✅ Screenshot attached to Allure successfully");
            } catch (Exception e) {
                System.err.println("Failed to attach screenshot: " + e.getMessage());
            }
        }
    }

    /**
     * Logging a step into Allure Report
     */
    public static void step(String stepDescription, Runnable runnable) {
        Allure.step(stepDescription, runnable::run);
    }
}
