import com.microsoft.playwright.*;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class HandleAlerts {
//playwright handles alerts automatically

    protected Playwright playwright;
    protected Browser browser;
    protected Page page;

    @BeforeSuite
    public void setup() {
        playwright = Playwright.create() ;
        BrowserContext context = browser.newContext();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000).setChannel("chrome"));
        page = browser.newPage();
    }


    @Test(priority = 1)
    public void acceptAlert()
    {
        page.onDialog(dailog->{
            String msg = dailog.message();
            dailog.accept();
        });

    }
    @Test(priority = 1)
    public void confirmBox()
    {
        page.onDialog(dailog->{
            String msg = dailog.message();
            dailog.dismiss();
        });
    }
    @Test(priority = 1)
    public void prompts()
    {
        page.onDialog(dailog->{
            String msg = dailog.message();
            dailog.accept("asdfnklfd");
        });

    }

}
