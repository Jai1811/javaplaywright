import com.microsoft.playwright.*;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class ShadowDOM {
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
//            context.storageState(new BrowserContext.StorageStateOptions().setPath());
    }
    //playwright does auto pearcing
    @Test
    public void accessShadowDOM(){

        //1. //ShadowRoot should be open
        Locator shadowRoot = page.locator("css selector for shadowRoot");
        shadowRoot.locator("").fill("");

        //1. //another way to interact
        page.locator("#cssselectorShadowRoot #cssselectorElementThatyouwantToAccess").click();

    }
}
