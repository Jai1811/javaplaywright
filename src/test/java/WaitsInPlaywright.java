import com.microsoft.playwright.*;
import com.microsoft.playwright.options.WaitForSelectorState;

public class WaitsInPlaywright {
    protected Playwright playwright;
    protected Browser browser;
    protected Page page;

    public  void setup() throws InterruptedException {
        //creating a playwright instance then creating a browser instance
        playwright = Playwright.create() ;
        BrowserContext context = browser.newContext();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000).setChannel("chrome"));
        page = browser.newPage();
        //wait for pages
        page.navigate("https://playwright.com", new Page.NavigateOptions().setTimeout(40000));
        //wait for locator
        page.locator("sdasd").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(20000));
        //waits per page
        page.wait();
//            context.storageState(new BrowserContext.StorageStateOptions().setPath());
    }

}
