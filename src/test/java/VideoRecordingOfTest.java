import com.microsoft.playwright.*;
import org.testng.annotations.BeforeSuite;

import java.nio.file.Paths;

public class VideoRecordingOfTest {
        protected Playwright playwright;
        protected Browser browser;
        protected Page page;

        @BeforeSuite
        public void setup() {
            //creating a playwright instance then creating a browser instance
            playwright = Playwright.create();
            browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000).setChannel("chrome"));
           BrowserContext context =  browser.newContext(new Browser.NewContextOptions().setRecordVideoSize(500,500).setRecordVideoDir(Paths.get(System.getProperty("user.dir"))));
            page= context.newPage();
            page.navigate("https://google.com");
            page.waitForTimeout(5000);
            System.out.println(this.page.video().path().toString());
            context.close();

            browser.close();
            page.close();

        }
    }

