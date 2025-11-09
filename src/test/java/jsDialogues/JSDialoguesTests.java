package jsDialogues;

import base.BaseTests;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.JavaScriptAlertsPage;

import static org.testng.Assert.*;

public class JSDialoguesTests extends BaseTests {

    private JavaScriptAlertsPage javaScriptAlertsPage;
    String resultText;

    @BeforeMethod
    public void setUpPages()
    {
        javaScriptAlertsPage = new JavaScriptAlertsPage(driver);
    }

    @Test
    public void testAlerts()
    {
        homePage.javascriptAlerts();
        resultText = "You successfully clicked an alert";

        javaScriptAlertsPage.triggerAlert()
                .alertClickToAccept();

        assertEquals(javaScriptAlertsPage.getResultText(), resultText, "Hi Mariz");
    }

    @Test
    public void testConfirm()
    {
        homePage.javascriptAlerts();

        resultText = "I am a JS Confirm";

        javaScriptAlertsPage.triggerConfirm();

        assertEquals(javaScriptAlertsPage.alertGetText(), resultText, "The text is incorrect");

        javaScriptAlertsPage.alertClickToCancel();

        assertEquals(javaScriptAlertsPage.getResultText(), "You clicked: Cancel", "The text is incorrect");
    }

    @Test
    public void testPrompt()
    {
        String text = "Route";
        resultText = "I am a JS prompt";

        homePage.javascriptAlerts();

        javaScriptAlertsPage.triggerPrompt()
                .alertSetText(text);

        assertEquals(javaScriptAlertsPage.alertGetText(),resultText, "The text is incorrect");

        javaScriptAlertsPage.alertClickToAccept();

        assertTrue(javaScriptAlertsPage.getResultText().contains(text), "The text is incorrect");
    }
}
