package utils;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Download;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import io.qameta.allure.Step;
import java.nio.file.Paths;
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
    var browserName = System.getProperty("browser");
    BrowserType.LaunchOptions options;
    playwright = Playwright.create();
    BrowserType browserType;
    if (browserName != null) {
      browserType = switch (browserName) {
        case "safari" -> playwright.webkit();
        case "firefox" -> playwright.firefox();
        default -> playwright.chromium();
      };
      options = new BrowserType.LaunchOptions().setHeadless(true);
    } else {
      browserType = playwright.chromium();
      options = new BrowserType.LaunchOptions()
          .setHeadless(false)
          .setSlowMo(100);
    }
    browser = browserType.launch(options);
  }

  @BeforeEach
  void setUp() {
    page = browser.newPage();
  }

  @AfterEach
  void tearDown() {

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

  @Step("Скачать файл")
  public void download(Runnable downloadAction) {
    var download = page.waitForDownload(downloadAction);
    var fileName = download.suggestedFilename();
    download.saveAs(Paths.get("build/downloads/" + fileName));
  }
}
