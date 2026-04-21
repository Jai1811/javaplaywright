import com.microsoft.playwright.*;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import java.nio.file.Path;

public class UploadFiles {

private Playwright playwright;
private Browser browser;
private Page page;

@BeforeSuite
    private  void setup()
    {
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(3000));
        page = browser.newPage();
    }
@Test(priority = 1)
    public void verifyFileUploadForElementsWithTag()
    {
        page.navigate("");
        page.getByText("").setInputFiles(Path.of(""));
        Path []files = {Path.of(""),Path.of("")};
        page.locator("").setInputFiles(files);
    }
    @Test(priority = 2)
    public void verifyFileUploadForElementsWithoutTag()
    {
        FileChooser fileChooser = page.waitForFileChooser(()-> page.locator("").click());
        fileChooser.setFiles(Path.of(""));
    }


}
