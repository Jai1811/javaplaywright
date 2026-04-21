import com.microsoft.playwright.*;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class WindowHandle {

    protected Playwright playwright;
    protected Browser browser;
    protected BrowserContext browserContext;
    protected Page page;

    @BeforeSuite
    public  void setup(){
    playwright = Playwright.create() ;
    browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000).setChannel("chrome"));
    browserContext = browser.newContext();
    page = browser.newPage();
}
@Test
public void windowHandle()
{
    //actions that brings a new page
    Page newPage = browserContext.waitForPage(()->
    {
        page.locator("").click();
    });

    newPage.locator("").click();

    //how to toggle to pages
    page.bringToFront();
    newPage.bringToFront();

    newPage.close();

    //mutiple windows like 3-4 and switchToASpecificTab


}
@Test
    public void windowsHandlw(){
        Locator allWindowLinks=page.locator("");
        for (int i = 0; i <allWindowLinks.count() ; i++)
        {
            allWindowLinks.nth(i).click();
        }
        for (Page e: browserContext.pages())
        {
            if(e.title()=="dasd"){
                e.bringToFront();
                //perform your operations here...
                break;
            };
        }

}
}
