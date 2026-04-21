import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import org.testng.annotations.Test;

public class playwirightAutoSuggestion {


    @Test
    public void verifyTextContentFromLocator()
    {
       Browser browser =  Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(3000));
       Page page = browser.newPage();
       page.navigate("https://www.google.com");
       page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Reject all")).click();
        page.locator("xpath= //textarea[@title='Search']").fill("ipl");
       Locator locator = page.locator("xpath=//ul[@role='listbox']//li");
       System.out.print(locator.count());
        for (int i = 0; i < locator.count(); i++) {
            String text = locator.nth(i).innerText();
            System.out.println(text);
            if (text.contains("ipl 2026")) {
                locator.nth(i).click();
                break;
            }

        }
        page.close();
        browser.close();
    }
}
