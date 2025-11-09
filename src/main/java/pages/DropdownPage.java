package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class DropdownPage {
    private WebDriver driver;
    private By dropdown = By.id("dropdown"); // Locator for dropdown


    public DropdownPage(WebDriver driver){
        this.driver = driver;
    }

    public void selectFromDropDown(String option){
        findDropdownElement().selectByVisibleText(option);
    }

    public List<String> getSelectedOptions()
    {
        // Get all selected option elements from the dropdown
        List<WebElement> optionsElements = findDropdownElement().getAllSelectedOptions();

        // Create a list to hold the text of the selected options
        List<String> optionText = new ArrayList<>();
        for(WebElement element:optionsElements){
            optionText.add(element.getText());
        }
        return optionText;
    }

    // Alternative implementation using streams
    /*
    Stream is a sequence of elements supporting sequential and parallel aggregate operations.
    The stream API allows us to process collections of objects in a functional style.
    In this case, we are using streams to transform a list of WebElement objects into a list of their text representations.
     */
    public List<String> getSelectedOption()
    {
        return findDropdownElement().getAllSelectedOptions()
                .stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    private Select findDropdownElement() {
        return new Select(driver.findElement(dropdown));
    }
}
