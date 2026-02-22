package base;

import com.microsoft.playwright.*;
import core.config.GeneralConfiguration;
import core.config.WebsiteConfiguration;
import core.utils.AllureManager;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Core Base Test Class
 * 
 * @author Firnan Sholihuda
 */
public abstract class BaseTest {
    protected Playwright playwright;
    protected Browser browser;
    protected BrowserContext context;
    public Page page;
    private boolean isHeadless;

    // Abstract method to be implemented by child classes to set the initial URL if
    // needed
    public abstract void initInstance();

    @BeforeSuite
    @Parameters({ "Browser" })
    public void onBeforeSuite(@Optional("") String browserMode) {
        WebsiteConfiguration.getInstance();
        initWebDriver(browserMode);
    }

    @AfterSuite(alwaysRun = true)
    public void onAfterSuite() {
        safeClose(browser);
        safeClose(playwright);
    }

    @BeforeMethod(alwaysRun = true)
    @Parameters("Browser")
    public void onBeforeMethod(@Optional("") String browserMode) {
        createFreshTestContext();
        initInstance();
    }

    @AfterMethod(alwaysRun = true)
    public void onAfterMethod(ITestResult result) {
        if (!result.isSuccess() && page != null && !page.isClosed()) {
            try {
                AllureManager.attachScreenshot("Failure Screenshot - " + result.getName(), page);
            } catch (Exception e) {
                System.err.println("Failed to attach screenshot: " + e.getMessage());
            }
        }

        saveTraceIfFailed(result);
        safeClose(page);
        safeClose(context);
    }

    private void initWebDriver(String browserMode) {
        playwright = Playwright.create();
        GeneralConfiguration.getInstance().setPlaywright(playwright);

        List<String> launchArgs = new ArrayList<>();
        isHeadless = browserMode.equalsIgnoreCase("--headless")
                || System.getProperty("headless", "true").equalsIgnoreCase("true");

        if (isHeadless) {
            launchArgs.add("--headless=new");
            launchArgs.add("--window-size=1920,1080");
        } else {
            launchArgs.add("--start-maximized");
        }

        BrowserType.LaunchOptions launchOptions = new BrowserType.LaunchOptions()
                .setChannel("chrome")
                .setHeadless(isHeadless)
                .setArgs(launchArgs);

        browser = playwright.chromium().launch(launchOptions);
    }

    private void createFreshTestContext() {
        context = browser.newContext(new Browser.NewContextOptions().setIgnoreHTTPSErrors(true));

        // Start tracing
        context.tracing().start(new Tracing.StartOptions()
                .setScreenshots(true)
                .setSnapshots(true)
                .setSources(true));

        try {
            context.tracing().startChunk();
        } catch (Exception ignored) {
        }

        page = context.newPage();
    }

    private void saveTraceIfFailed(ITestResult result) {
        if (context == null || result == null)
            return;

        try {
            if (!result.isSuccess()) {
                Files.createDirectories(Paths.get("traces"));
                String name = result.getName() == null ? "unknown" : result.getName();
                String safeName = name.replaceAll("[^a-zA-Z0-9._-]+", "_");
                String ts = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss").format(LocalDateTime.now());
                Path out = Paths.get("traces", "trace-" + safeName + "-" + ts + ".zip");
                context.tracing().stopChunk(new Tracing.StopChunkOptions().setPath(out));
                System.out.println("Trace saved: " + out);
            } else {
                context.tracing().stopChunk();
            }
        } catch (Exception ignored) {
        }
    }

    private static void safeClose(AutoCloseable c) {
        if (c != null) {
            try {
                c.close();
            } catch (Exception ignored) {
            }
        }
    }
}
