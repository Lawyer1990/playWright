package extentions;

import com.microsoft.playwright.Page;
import io.qameta.allure.Allure;
import java.io.ByteArrayInputStream;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestWatcher;
import utils.BaseTest;

public class ScreenshotExtension implements TestWatcher {

  @Override
  public void testFailed(ExtensionContext context, Throwable cause) {
    Object instance = context.getRequiredTestInstance();

    if (instance instanceof BaseTest test) {
      Page page = test.getPage();

      if (page != null && !page.isClosed()) {
        byte[] screenshot = page.screenshot(
            new Page.ScreenshotOptions().setFullPage(true));
        Allure.addAttachment(
            "Screenshot on failure",
            "image/png",
            new ByteArrayInputStream(screenshot),
            ".png"
        );
      }

      test.closePage(); // закрываем ПОСЛЕ скриншота
    }
  }
}
