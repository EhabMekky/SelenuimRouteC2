package navigation;

import base.BaseTests;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.DynamicLoadingPage;
import pages.Ex1DynamicLoadingPage;
import pages.MultipleWindowsPage;
import pages.NewWindowPage;

import static org.testng.Assert.assertEquals;

public class NavigateTests extends BaseTests {
    private DynamicLoadingPage dynamicLoadingPage;
    private Ex1DynamicLoadingPage ex1DynamicLoadingPage;
    private MultipleWindowsPage multipleWindowsPage;
    private NewWindowPage newWindowPage;

    @BeforeMethod
    public void pageSetup()
    {
        dynamicLoadingPage = new DynamicLoadingPage(driver);
        ex1DynamicLoadingPage = new Ex1DynamicLoadingPage(driver);
        multipleWindowsPage = new MultipleWindowsPage(driver);
        newWindowPage = new NewWindowPage(driver);
    }

    @Test
    public void testNavigation()
    {
        homePage.clickDynamicLoading();
        dynamicLoadingPage.clickExample1();
        getWindowManager().goBack();
        getWindowManager().goForward();
        getWindowManager().refreshPage();
        getWindowManager().fullScreen();
    }

    @Test
    public void testSwitchToTab()
    {
        homePage.multipleWindows();
        multipleWindowsPage.clickLink();
        getWindowManager().switchToTab("New Window");
        assertEquals(newWindowPage.getText(), "New Window", "You are in the wrong tab!");

    }
}
