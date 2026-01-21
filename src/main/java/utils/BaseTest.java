package utils;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;

public abstract class BaseTest {

    protected static Playwright playwright;
    protected static Browser browser;
    protected Page page;

    @BeforeAll
    static void beforeAll() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(true)
        );
    }

    @BeforeEach
    void setUp() {
        page = browser.newPage();
    }

    // ❌ НЕ закрываем page здесь
    @AfterEach
    void tearDown() {
        // ничего
    }

    @AfterAll
    static void afterAll() {
        browser.close();
        playwright.close();
    }

    public Page getPage() {
        return page;
    }

    public void closePage() {
        if (page != null && !page.isClosed()) {
            page.close();
        }
    }
}
