package extentions;

import com.microsoft.playwright.Page;
import io.qameta.allure.Allure;
import java.io.ByteArrayInputStream;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestWatcher;

public class ScreenshotExtension implements TestWatcher {

  private static final ExtensionContext.Namespace NAMESPACE =
      ExtensionContext.Namespace.create("PlaywrightExtension");

  @Override
  public void testFailed(ExtensionContext context, Throwable cause) {
    var page = context.getStore(NAMESPACE).get("page", Page.class);

    if (page != null && !page.isClosed()) {
      try {
        byte[] screenshot = page.screenshot(
            new Page.ScreenshotOptions().setFullPage(true)
        );
        Allure.addAttachment(
            "Screenshot on failure",
            "image/png",
            new ByteArrayInputStream(screenshot),
            ".png"
        );
      } catch (Exception e) {
        System.err.println("Failed to take screenshot: " + e.getMessage());
      }
    }
  }
}
