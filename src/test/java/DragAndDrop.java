import com.microsoft.playwright.*;
import org.testng.annotations.BeforeSuite;

public class DragAndDrop {

    protected Playwright playwright;
    protected Browser browser;
    protected Page page;

    @BeforeSuite
    public  void setup(){
        //creating a playwright instance then creating a browser instance
        playwright = Playwright.create() ;
        BrowserContext context = browser.newContext();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000).setChannel("chrome"));
        page = browser.newPage();
        page.navigate("");

        page.locator("").dragTo(page.locator(""));
//            context.storageState(new BrowserContext.StorageStateOptions().setPath());
    }
}
