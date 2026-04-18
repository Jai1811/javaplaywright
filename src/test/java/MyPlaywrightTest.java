import com.microsoft.playwright.*;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import java.nio.file.Paths;

public class MyPlaywrightTest {

    protected Playwright playwright;
    protected Browser browser;
    protected Page page;

    @BeforeSuite
    public  void setup(){
            playwright = Playwright.create() ;
            Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
            page = browser.newPage();
    }
    @Test
    public void  navigationTest(){
        page.navigate("https://playwright.dev/");
        System.out.println(page.title());
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("example.png")));
    }
    @Test
    public void verifySomething(){

    }


    @AfterSuite
    public void tearDown() {
        if(browser!=null)
            browser.close();
        if (playwright!=null)
            playwright.close();
    }
}