package utils;

import com.microsoft.playwright.Page;
import io.qameta.allure.Step;
import java.nio.file.Paths;

public class BaseMethodsUtil {

  private BaseMethodsUtil() {

  }

  @Step("Скачать файл")
  public static void download(Runnable downloadAction, Page page) {
    var download = page.waitForDownload(downloadAction);
    var fileName = download.suggestedFilename();
    download.saveAs(Paths.get("build/downloads/" + fileName));
  }
}
