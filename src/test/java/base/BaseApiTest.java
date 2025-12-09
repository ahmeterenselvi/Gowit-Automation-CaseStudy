package base;

import com.microsoft.playwright.*;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;

public class BaseApiTest {

    protected static Playwright playwright;
    protected static Browser browser;

    protected BrowserContext context;
    protected APIRequestContext api;

    @BeforeAll
    public static void setupGlobal() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true));
    }

    @AfterAll
    public static void tearDownGlobal() {
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
    }

    @BeforeEach
    public void setupContext() {
        context = browser.newContext();
        api = context.request();
    }

    @AfterEach
    public void closeContext() {
        if (context != null) context.close();
    }

    /**
     * Tüm API test sınıflarının kullanabileceği ortak Mock metodu.
     */
    protected void mockApiRoute(String url, int status, String jsonBody) {
        context.route(url, route -> route.fulfill(new Route.FulfillOptions()
                .setStatus(status)
                .setContentType("application/json")
                .setBody(jsonBody)));
    }
}