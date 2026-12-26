package tests;

import com.microsoft.playwright.Page;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AlertsAndWindowsTest extends BaseTest {

    @Test
    public void handleJsConfirmAndPromptDialogs() {
        page.navigate(BASE_URL + "/javascript_alerts");

        page.onceDialog(dialog -> dialog.dismiss());
        page.getByText("Click for JS Confirm").click();
        Assert.assertEquals(page.locator("#result").textContent(), "You clicked: Cancel");

        page.onceDialog(dialog -> dialog.accept("Playwright QA"));
        page.getByText("Click for JS Prompt").click();
        Assert.assertEquals(page.locator("#result").textContent(), "You entered: Playwright QA");
    }

    @Test
    public void verifyMultipleWindowPopupNavigation() {
        page.navigate(BASE_URL + "/windows");

        Page popup = page.waitForPopup(() -> page.getByText("Click Here").click());
        popup.waitForLoadState();
        Assert.assertEquals(popup.locator("h3").textContent(), "New Window");
        popup.close();
    }
}
