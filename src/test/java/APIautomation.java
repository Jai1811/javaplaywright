import com.fasterxml.jackson.databind.JsonNode;
import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Playwright;
import org.testng.annotations.Test;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;


public class APIautomation {
    @Test
    public void getRequest() throws IOException {
        Playwright playwright = Playwright.create();
        APIRequest request = playwright.request();
        APIRequestContext apiRequestContext = request.newContext();

        APIResponse response =  apiRequestContext.get("https://gorest.co.in/public/v2/users");
        System.out.println(response.statusText());

        //deserialization
        ObjectMapper  mapper = new ObjectMapper();
        JsonNode node = mapper.readTree(response.body());
        System.out.println(node.toPrettyString());

        System.out.println(response.status());

    }
}
