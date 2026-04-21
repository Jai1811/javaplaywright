import com.microsoft.playwright.*;
import org.testng.annotations.BeforeSuite;
import static com.microsoft.playwright.Playwright.create;

public class HandleSSLCertification {

    protected Browser browser;
    protected Page page;

    @BeforeSuite
    public  void setup(){
        //creating a playwright instance then creating a browser instance

        browser = create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000).setChannel("chrome"));
        Browser.NewContextOptions contextOptions = new Browser.NewContextOptions();
        contextOptions.setIgnoreHTTPSErrors(true);
        BrowserContext  context  = browser.newContext(contextOptions);
        page = context.newPage();
        page.navigate("https://");
//            context.storageState(new BrowserContext.StorageStateOptions().setPath());
    }
}
