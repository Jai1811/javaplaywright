import com.microsoft.playwright.*;
import org.testng.annotations.BeforeSuite;

public class KeyboardActions {
    protected Playwright playwright;
    protected Browser browser;
    protected Page page;

    @BeforeSuite
    public  void setup(){
        //creating a playwright instance then creating a browser instance
        playwright = Playwright.create() ;
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000).setChannel("chrome"));
        page = browser.newPage();
        page.navigate("https://www.google.com");
        page.keyboard().press("Meta+A");
        page.keyboard().press("Meta+C");
        Locator locator = page.locator("");
        locator.focus();


        

//            context.storageState(new BrowserContext.StorageStateOptions().setPath());
    }
}
