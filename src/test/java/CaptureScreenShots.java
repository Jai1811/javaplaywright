import com.microsoft.playwright.*;
import org.testng.annotations.BeforeSuite;

import java.nio.file.Paths;

public class CaptureScreenShots {
    protected Playwright playwright;
    protected Browser browser;
    protected Page page;

    @BeforeSuite
    public  void setup(){
        //creating a playwright instance then creating a browser instance
        playwright = Playwright.create() ;
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000).setChannel("chrome"));
        BrowserContext context = browser.newContext();
        page = browser.newPage();
        page.navigate("https://");
        page.locator("").screenshot(new Locator.ScreenshotOptions().setPath(Paths.get("ElementScreenshot.png")));
        page.screenshot(new Page.ScreenshotOptions().setFullPage(true).setPath(Paths.get("screenshot1.png")));
        page.close();
        browser.close();

//            context.storageState(new BrowserContext.StorageStateOptions().setPath());
    }
}
