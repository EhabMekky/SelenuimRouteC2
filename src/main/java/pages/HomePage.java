package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    private WebDriver driver;

    // Constructor
    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    //Methods
    public void clickFormAuth() {
        clickLink("Form Authentication");
    }

    public void clickDropdown() {
        clickLink("Dropdown");
    }

    public void clickHovers() {
        clickLink("Hovers");
    }

    public void javascriptAlerts() {
        clickLink("JavaScript Alerts");
    }

    public void clickEntryAd()
    {
        clickLink("Entry Ad");
    }

    public void clickDynamicLoading()
    {
        clickLink("Dynamic Loading");
    }

    public void multipleWindows()
    {
        clickLink("Multiple Windows");
    }

    public void clickInfiniteScroll()
    {
        clickLink("Infinite Scroll");
    }

    public void clickKeyPresses()
    {
        clickLink("Key Presses");
    }

    public void clickFileUpload()
    {
        clickLink("File Upload");
    }

    public void clickFrames()
    {
        clickLink("Frames");
    }

    private void clickLink(String linkText)
    {
        driver.findElement(By.linkText(linkText)).click();
    }
}
