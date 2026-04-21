import com.microsoft.playwright.*;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import java.util.List;
import java.util.regex.Pattern;

public class HandleFrame {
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
    @Test(priority = 0 )
    public void switchToFrame()
    {
       List<Frame> frames =  page.frames();
       FrameLocator frame = page.frameLocator("");
       frame.locator("").fill("asda");

       //only if the frame is having a name
       page.frame("").locator("").fill("asda");
       //frame will always have a src tag having a link which is basically the source of the frame
       Frame frame1 = page.frameByUrl(Pattern.compile(".*login.*"));

       frame1.locator("").fill("asda");





    }

}
