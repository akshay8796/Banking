package utilities;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ActionDriver {

    private WebDriver driver;
    private Actions actions;
    private WebDriverWait wait;

    public ActionDriver(WebDriver driver) {
        this.driver = driver;
        this.actions = new Actions(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // Default 10 seconds wait
    }
 // ===================== WAITS FOR OVERLAY / VISIBILITY =====================

 // Loading overlay ke appear hone ka wait karke fir disappear hone ka wait karein (Firefox ke liye best)
    public void waitForElementToDisappear(WebElement element) {
        try {
            // 1. Pehle thoda wait karein taaki agar overlay aana ho toh aa jaye
            wait.until(ExpectedConditions.visibilityOf(element));
            // 2. Phir uske gayab hone ka wait karein
            wait.until(ExpectedConditions.invisibilityOf(element));
        } catch (Exception e) {
            // Agar overlay aaya hi nahi ya pehle se gayab tha toh exception catch ho jayegi aur test aage chal padega
        }
    }
    // ===================== BASIC ACTIONS =====================

    public void enterText(WebElement element, String text) {
        wait.until(ExpectedConditions.visibilityOf(element));
        element.clear();
        element.sendKeys(text);
    }
    public void click(WebElement element) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(element));
            element.click();
        } catch (org.openqa.selenium.ElementClickInterceptedException e) {
            org.openqa.selenium.JavascriptExecutor js = (org.openqa.selenium.JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", element);
        }
    }
 // Normal WebElements ka text read karne ke liye
    public String getText(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
        return element.getText();
    }

    // ===================== DROPDOWN METHODS =====================

    public void selectByVisibleText(WebElement element, String text) {
        wait.until(ExpectedConditions.visibilityOf(element));
        Select select = new Select(element);
        select.selectByVisibleText(text);
    }

    public boolean isSelected(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
        return element.isSelected();
    }
    
 // NAYA METHOD: Dropdown mein jo value select ho rakhi hai, usko read (get) karne ke liye
    public String getSelectedOptionText(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
        Select select = new Select(element);
        return select.getFirstSelectedOption().getText();
    }

    // ===================== WAIT & TITLE METHODS =====================

    // Page ka title wait karne ke liye
    public boolean waitForPageTitle(String expectedTitle) {
        try {
            return wait.until(ExpectedConditions.titleIs(expectedTitle));
        } catch (Exception e) {
            return false;
        }
    }

    // Current page ka title lene ke liye
    public String getPageTitle() {
        return driver.getTitle();
    }
 // ===================== GET ATTRIBUTE METHOD =====================

    // Input fields ke andar jo type kiya hai, use read karne ke liye
   
    
    public String getInputValue(WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement visibleElement = wait.until(ExpectedConditions.visibilityOf(element));
        
        // Selenium 4 ka getDomProperty() use karke 'value' attribute/property nikalenge
        String value = visibleElement.getDomProperty("value");
        return (value != null) ? value.trim() : "";
    }
}