package entryAd;

import base.BaseTests;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.EntryAdPage;

import static org.testng.Assert.assertEquals;

public class ModalsTests extends BaseTests {
    private EntryAdPage entryAdPage;
    String expectedText = "Entry Ad";

    @BeforeMethod
    public void pageSetup()
    {
        entryAdPage = new EntryAdPage(driver);
    }

    @Test
    public void testModels() throws InterruptedException {
        homePage.clickEntryAd();

        Thread.sleep(5000); // you will wait for 5 seconds

        entryAdPage.closeModal()
                   .clickOnLink();
        assertEquals(entryAdPage.getText(), expectedText,
                "The modal was not closed");
    }
}
