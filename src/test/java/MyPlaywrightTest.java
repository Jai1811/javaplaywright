import com.microsoft.playwright.*;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import org.testng.annotations.*;
import java.nio.file.Paths;
import java.util.regex.Pattern;

public class MyPlaywrightTest {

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
//            context.storageState(new BrowserContext.StorageStateOptions().setPath());
    }
    @Test(priority = 0 )
    public void  navigationTest(){
        {
            page.navigate("https://playwright.dev/");
            page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("example.png")));
            PlaywrightAssertions.assertThat(page).hasTitle("Fast and reliable end-to-end testing for modern web apps | Playwright");}

    }
    @Test(priority = 1 )
    public void clickOnDocsAndVerifyTitle(){
        page.locator("a:has-text('Docs')").click();
//        page.locator("").last().click();
//        page.locator("").nth(2).click();
        PlaywrightAssertions.assertThat(page).hasTitle("Installation | Playwright");
        PlaywrightAssertions.assertThat(page).hasURL(Pattern.compile("docs/intro"));
       //playwright debugger
        page.pause();

    }
    @Test(priority = 2 )
    public void checkdropdownMutiselectdpdwRadioButton(){
//        page.locator("page.locator(\"a:has-text('Getting Started')\")").click();
//        PlaywrightAssertions.assertThat(page.locator("")).isChecked();

//        page.locator("#select").selectOption("");
//        page.locator("a:has-text('Dropdown')").selectOption(new String[]{"goa","Karnatka"});
//        PlaywrightAssertions.assertThat(page.locator("")).isEnabled();
//        page.waitForTimeout(3000);

    }
    @Test(priority = 3 )
    public void verifyTextContentFromLocator(){
        String expected = page.locator("").textContent();
        String expected2 = page.locator("").innerText();
        String expected3 = (String)page.evaluate("document.getElementByClass('textContent')[0].textContent");
        PlaywrightAssertions.assertThat(page.locator("")).containsText(Pattern.compile(expected));
    }

    @AfterSuite(enabled = false)
    public void tearDown() {
        if(browser!=null)
            browser.close();
        if (playwright!=null)
            playwright.close();
    }
}