package extentions;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import java.util.Optional;
import org.junit.jupiter.api.extension.AfterEachCallback;
import org.junit.jupiter.api.extension.BeforeEachCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.ParameterContext;
import org.junit.jupiter.api.extension.ParameterResolver;

public class PlaywrightExtension implements BeforeEachCallback, AfterEachCallback, ParameterResolver {

  private static final ExtensionContext.Namespace NAMESPACE = ExtensionContext.Namespace.create(PlaywrightExtension.class);
  private static final String PLAYWRIGHT = "playwright";
  private static final String BROWSER = "browser";
  private static final String PAGE = "page";


  @Override
  @SuppressWarnings("resource")
  public void beforeEach(ExtensionContext context) {
    final double timeoutMs = 10000;

    var playwright = Playwright.create();

    var browserName = System.getProperty(BROWSER);
    BrowserType browserType;
    BrowserType.LaunchOptions options;

    // Логика выбора браузера из вашего исходного кода
    if (browserName != null) {
      browserType = switch (browserName.toLowerCase()) {
        case "safari" -> playwright.webkit();
        case "firefox" -> playwright.firefox();
        default -> playwright.chromium();
      };
      options = new BrowserType.LaunchOptions().setHeadless(true);
    } else {
      browserType = playwright.chromium();
      options = new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(100);
    }

    var browser = browserType.launch(options);
    var browserContext = browser.newContext();
    var page = browserContext.newPage();
    page.setDefaultTimeout(timeoutMs);

    // Сохраняем все ресурсы в Store текущего теста
    var store = context.getStore(NAMESPACE);
    store.put(PLAYWRIGHT, playwright);
    store.put(BROWSER, browser);
    store.put(PAGE, page);
  }

  @Override
  public void afterEach(ExtensionContext context) {
    ExtensionContext.Store store = context.getStore(NAMESPACE);

    // Закрываем всё в обратном порядке
    Optional.ofNullable(store.get(PAGE, Page.class)).ifPresent(Page::close);
    Optional.ofNullable(store.get(BROWSER, Browser.class)).ifPresent(Browser::close);
    Optional.ofNullable(store.get(PLAYWRIGHT, Playwright.class)).ifPresent(Playwright::close);
  }

  // Разрешаем JUnit передавать Page в параметры методов
  @Override
  public boolean supportsParameter(ParameterContext parameterContext, ExtensionContext extensionContext) {
    return parameterContext.getParameter().getType() == Page.class;
  }

  @Override
  public Object resolveParameter(ParameterContext parameterContext, ExtensionContext extensionContext) {
    return extensionContext.getStore(NAMESPACE).get(PAGE, Page.class);
  }
}