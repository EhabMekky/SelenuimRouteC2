package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Ex1DynamicLoadingPage {
    private WebDriver driver;
    private By startButton = By.cssSelector("#start button");
    private By loadedText = By.cssSelector("#finish h4");
    private By loadingBar = By.id("loading");

    public Ex1DynamicLoadingPage(WebDriver driver){
        //implicit wait => check each 0.5 second for element presence
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        this.driver = driver;
    }

    public void clickStartButton()
    {
        driver.findElement(startButton).click();

        // Explicit waiting
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until((ExpectedConditions.invisibilityOf(driver.findElement(loadingBar))));

        // Fluent Wait
        FluentWait<WebDriver> waitFluent = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(5))
                .pollingEvery(Duration.ofSeconds(1))
                .ignoring(Exception.class);
        waitFluent.until(driver1 -> driver.findElement(loadedText).isDisplayed());
    }

    public String getLoadedText()
    {
        return driver.findElement(loadedText).getText();
    }
}
