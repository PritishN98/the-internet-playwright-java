package tests;

import com.microsoft.playwright.Locator;
import java.util.List;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DynamicAndTablesTest extends BaseTest {

    @Test
    public void dynamicLoadingRendersHiddenElement() {
        page.navigate(BASE_URL + "/dynamic_loading/1");
        page.locator("#start button").click();

        Locator finishText = page.locator("#finish h4");
        finishText.waitFor();
        Assert.assertEquals(finishText.textContent().trim(), "Hello World!");
    }

    @Test
    public void extractEmailsFromSortableWebTable() {
        page.navigate(BASE_URL + "/tables");

        List<String> emails = page.locator("#table1 tbody tr td:nth-child(3)").allTextContents();
        Assert.assertEquals(emails.size(), 4);
        Assert.assertTrue(emails.contains("jsmith@gmail.com"));
        Assert.assertTrue(emails.contains("fbach@yahoo.com"));
    }
}
