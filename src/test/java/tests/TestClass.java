package tests;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import java.util.regex.Pattern;
import org.junit.jupiter.api.Test;

class TestClass {

  @Test
  void checkSeveralThreadsOne(Page page) throws InterruptedException {
    page.navigate("https://playwright.dev");
    Thread.sleep(5000);
    assertThat(page).hasTitle(Pattern.compile("Playwright"));
    page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Get started")).click();
  }

  @Test
  void checkSeveralThreadsTwo(Page page) {
    page.navigate("https://google.com");
    page.getByTitle("Поиск").fill("Playwright что такое");
    page.getByText("playwright что такоеПоказать больше").click();

    assertThat(page.locator("section")).containsText(
        "Playwright — это современный фреймворк с открытым исходным кодом от Microsoft для автоматизации тестирования веб-приложений, позволяющий писать надежные сквозные (E2E) тесты для браузеров Chromium (Chrome/Edge), Firefox и WebKit (Safari) с помощью единого API на языках Python, Node.js (JavaScript/TypeScript), Java и .NET, отличающийся скоростью, стабильностью и поддержкой новых функций браузеров.");
  }
}
