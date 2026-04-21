import com.microsoft.playwright.*;
import org.testng.annotations.BeforeSuite;

public class JavascriptPlaywright {

    protected Playwright playwright;
    protected Browser browser;
    protected Page page;

    @BeforeSuite
    public  void setup(){
        //creating a playwright instance then creating a browser instance
        playwright = Playwright.create() ;
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000).setChannel("chrome"));
        page = browser.newPage();
        page.navigate("https://www.google.com");
        double heightOfELement =  page.locator("").boundingBox().height;
        System.out.println(heightOfELement);
        //evaluate method helps in running the javascript method
        page.evaluate("document.getElementById(\" \").click()");

        //from locator
        Locator locator = page.locator("");
        locator.evaluate("locator => checkbox.click()");
//            context.storageState(new BrowserContext.StorageStateOptions().setPath());
    }
}
