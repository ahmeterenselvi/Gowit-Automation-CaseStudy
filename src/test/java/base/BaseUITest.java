package base;

import com.microsoft.playwright.*;
import org.junit.jupiter.api.*;

public class BaseUITest {
    protected static Playwright playwright;
    protected static Browser browser;
    protected BrowserContext context;
    protected Page page;

    protected static final String BASE_URL = "https://demoblaze.com/";

    @BeforeAll
    public static void setupGlobal() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false)
        );
    }

    @AfterAll
    public static void tearDownGlobal() {
        if (browser != null) {
            browser.close();
        }
        if (playwright != null) {
            playwright.close();
        }
    }

    @BeforeEach
    public void setupContext() {
        context = browser.newContext();
        page = context.newPage();

        page.navigate(BASE_URL);
    }

    @AfterEach
    public void closeContext() {
        if (context != null) {
            context.close();
        }
    }
}