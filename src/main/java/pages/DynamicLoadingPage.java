package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DynamicLoadingPage {
    private WebDriver driver;
    private By example1 = By.partialLinkText("Example 1");
    private By example2 = By.partialLinkText("Example 2");

    public DynamicLoadingPage(WebDriver driver){
        this.driver = driver;
    }

    public DynamicLoadingPage clickExample1()
    {
        driver.findElement(example1).click();
        return this;
    }

    public DynamicLoadingPage clickExample2()
    {
        driver.findElement(example2).click();
        return this;
    }
}
