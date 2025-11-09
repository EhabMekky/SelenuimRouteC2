package utils;

import org.openqa.selenium.WebDriver;

import java.util.Set;

public class WindowManager {
    private WebDriver driver;
    //private WebDriver.Navigation navigation;

    public WindowManager(WebDriver driver){
        this.driver = driver;
      //  navigation = driver.navigate();
    }

    public void goBack()
    {
        driver.navigate().back();
    }
    public void goForward()
    {
        driver.navigate().forward();
    }
    public void goToURL(String url)
    {
        driver.navigate().to(url);
    }
    public void refreshPage()
    {
        driver.navigate().refresh();
    }
    public void fullScreen()
    {
        driver.manage().window().maximize();
    }

    public void switchToTab(String title)
    {
        Set<String> windowHandles = driver.getWindowHandles();
        System.out.println("No of tabs" + windowHandles.size());

        for(String windowHandle:windowHandles)
        {
            driver.switchTo().window(windowHandle);
                    if(title.equals(driver.getTitle()))
                        break;
        }
    }

}
