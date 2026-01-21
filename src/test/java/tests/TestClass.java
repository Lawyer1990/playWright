package tests;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import extentions.ScreenshotExtension;
import java.util.regex.Pattern;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import utils.BaseTest;

@ExtendWith(ScreenshotExtension.class)
class TestClass extends BaseTest {

  @Test
  void openPage() {
    page.navigate("https://playwright.dev");
    assertThat(page).hasTitle(Pattern.compile("Playwright1"));
    page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Get started")).click();
  }
}
