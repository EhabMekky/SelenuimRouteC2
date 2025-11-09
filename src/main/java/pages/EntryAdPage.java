package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class EntryAdPage {
    private WebDriver driver;
    private By closeElementLocator = By.xpath("//p[text()='Close']");
    private By enteryAdLocator = By.xpath("//h3[text()='Entry Ad']");
    private By link = By.id("restart-ad");

    public EntryAdPage(WebDriver driver){
        this.driver = driver;
    }

    public EntryAdPage closeModal(){
        driver.findElement(closeElementLocator).click();
        return this;
    }
    public String getText()
    {
        return driver.findElement(enteryAdLocator).getText();
    }
    public EntryAdPage clickOnLink() {
        driver.findElement(link).click();
        return this;
    }
}
