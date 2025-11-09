package waits;

import base.BaseTests;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.DynamicLoadingPage;
import pages.Ex1DynamicLoadingPage;

import static org.testng.Assert.assertEquals;

public class WaitTest extends BaseTests {
    private DynamicLoadingPage dynamicLoadingPage;
    private Ex1DynamicLoadingPage ex1DynamicLoadingPage;
    private String expectedText = "Hello World!";

    @BeforeMethod
    public void pageSetup()
    {
        dynamicLoadingPage = new DynamicLoadingPage(driver);
        ex1DynamicLoadingPage = new Ex1DynamicLoadingPage(driver);
    }

    @Test
    public void testWait()
    {
        homePage.clickDynamicLoading();
        dynamicLoadingPage.clickExample1();
        ex1DynamicLoadingPage.clickStartButton();
        assertEquals(ex1DynamicLoadingPage.getLoadedText(), expectedText, "The text is incorrect");
    }
}
