package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

    // Constructor
    public HomePage(WebDriver driver) {
        super(driver);
    }
  
    // ===================== LOCATORS =====================
 // NAYA LOCATOR: Account Balance ke liye (Aapke bataye gaye XPath ke according)
    @FindBy(xpath = "//span[@id='accountBalance']")
    private WebElement text_accountBalance;
    
    // Account Management Elements
    @FindBy(xpath = "//input[@id='accountNumber']")
    private WebElement text_accountNumber;

    @FindBy(xpath = "//input[@id='accountHolder']")
    private WebElement text_accountHolder;

    @FindBy(xpath = "//select[@id='accountType']")
    private WebElement dropdown_accountType;

    // Menu Item
    @FindBy(xpath = "//a[contains(text(),'💳 Quick Transactions')]")
    private WebElement link_quickTransactions;


    // ===================== ACTION METHODS =====================
 // 3. NAYA METHOD: Account Balance Get Karein
    public int getAccountBalance() {
    	// Step 1: Text fetch kiya (e.g., "$5,000.00" ya "5000")
        String balanceText = act.getText(text_accountBalance);
        logger.info("Raw Account Balance fetched: " + balanceText);
        
        // Step 2: Unwanted characters ($, commas, spaces) ko remove karein
        // "[^0-9.]" ka matlab hai ki sirf numbers (0-9) aur decimal (.) ko rakho
        String cleanBalanceText = balanceText.replaceAll("[^0-9.]", ""); 
        
        // Step 3: String ko number mein convert karein. 
        // Pehle Double mein karte hain taaki decimals handle ho jayein, fir int mein cast kar denge
        double exactBalance = Double.parseDouble(cleanBalanceText);
        int finalBalance = (int) exactBalance; // Agar aapko strictly integer hi chahiye
        
        logger.info("Converted Account Balance to Integer: " + finalBalance);
        return finalBalance;
    } 
    
 // 1. Account Number Get Karein (Input field ke liye getDomProperty use hoga)
    public String getAccountNumber() {
        // act.getDomProperty() ya agar direct element se karna ho toh:
        String accNum = text_accountNumber.getDomProperty("value");
        logger.info("Fetched Account Number: " + accNum);
        return accNum != null ? accNum.trim() : "";
    }

    // 2. Account Holder Get Karein (Input field ke liye getDomProperty use hoga)
    public String getAccountHolderName() {
        String accHolder = text_accountHolder.getDomProperty("value");
        logger.info("Fetched Account Holder: " + accHolder);
        return accHolder != null ? accHolder.trim() : "";
    }

    // 3. Account Type Select Karein (Test class se value pass hogi)
    public void selectAccountType(String accountType) {
        logger.info("Selecting Account Type: " + accountType);
        act.selectByVisibleText(dropdown_accountType, accountType);
    }

 // 4. Quick Transactions par click karein
    public void clickQuickTransactionsMenu() {
        logger.info("Clicking on 'Quick Transactions' menu");
        act.click(link_quickTransactions);
    }
}