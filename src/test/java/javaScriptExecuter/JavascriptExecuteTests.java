package javaScriptExecuter;

import base.BaseTests;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.InfiniteScrollPage;

public class JavascriptExecuteTests extends BaseTests {
    private InfiniteScrollPage infiniteScrollPage;


    @BeforeMethod
    public void pageSetup()
    {
        infiniteScrollPage = new InfiniteScrollPage(driver);
    }

    @Test
    public void testScrollParagraph()
    {
        homePage.clickInfiniteScroll();

        infiniteScrollPage.scrollToParagraph(5);
    }
}
