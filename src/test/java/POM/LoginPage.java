package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//input[@id='username']")
    private WebElement txtUsername;

    @FindBy(xpath = "//input[@id='password']")
    private WebElement txtPassword;

    @FindBy(xpath = "//select[@id='appName']")
    private WebElement drpAppName;

    @FindBy(xpath = "//button[text()='Login']")
    private WebElement btnLogin;

    @FindBy(xpath = "//input[@type='checkbox']")
    private WebElement chkRememberMe;

    // ===================== ACTIONS =====================

    public void enterUsername(String username) {
        act.enterText(txtUsername, username);
    }

    public void enterPassword(String password) {
        act.enterText(txtPassword, password);
    }

    public void selectAppName(String appName) {
        act.selectByVisibleText(drpAppName, appName);
    }

    public void clickRememberMe() {
        if (!act.isSelected(chkRememberMe)) {
            act.click(chkRememberMe);
        }
    }

    public void clickLogin() {
        act.click(btnLogin);
    }

    // Page Title validate karne ka method jo ActionDriver use karega
    public boolean verifyLoginPageTitle(String expectedTitle) {
        return act.waitForPageTitle(expectedTitle);
    }

    public String getCurrentTitle() {
        return act.getPageTitle();
    }
}