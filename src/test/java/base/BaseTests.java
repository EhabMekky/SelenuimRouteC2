package base;
import com.google.common.io.Files;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import pages.HomePage;
import utils.WindowManager;

import java.io.File;


public class BaseTests {
    protected WebDriver driver;
    protected HomePage homePage;

    @BeforeTest
    public void setUp()
    {
        driver = new ChromeDriver();
    }

    @BeforeMethod
    public void goHome()
    {
        driver.get("https://the-internet.herokuapp.com/");
        homePage = new HomePage(driver);
    }

    @AfterMethod
    public void failureCapture(ITestResult result)
    {
        if(ITestResult.FAILURE == result.getStatus()) {
            var screenshot = (TakesScreenshot) driver;
            File screenFile = screenshot.getScreenshotAs(OutputType.FILE);

            try {
                Files.move(screenFile, new File("resources/screenshots/" + result.getName() + ".png"));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @AfterClass
    public void tearDown()
    {
        driver.quit();
    }

    public WindowManager getWindowManager(){
        return new WindowManager(driver);
    }
}
