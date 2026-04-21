import com.microsoft.playwright.*;
import org.testng.annotations.BeforeSuite;

import java.nio.file.Path;
import java.nio.file.Paths;


public class TraceViewer {

    protected Playwright playwright;
    protected Browser browser;
    protected Page page;

    @BeforeSuite
    public  void setup(){
        //creating a playwright instance then creating a browser instance
        playwright = Playwright.create() ;
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(5000).setChannel("chrome"));
        BrowserContext context = browser.newContext();
        context.tracing().start(new Tracing.StartOptions().setScreenshots(true).setSnapshots(true).setSources(true));

        page = context.newPage();
        page.navigate("https://google.com");

        context.tracing().stop(new Tracing.StopOptions().setPath(Paths.get("Tracing.zip")));
        page.close();
        browser.close();

//            context.storageState(new BrowserContext.StorageStateOptions().setPath());
    }
}
