package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class QuickTransactionPage extends BasePage {

    public QuickTransactionPage(WebDriver driver) {
        super(driver);
    }

    // ===================== LOCATORS =====================

    @FindBy(xpath = "//select[@id='transactionType']") 
    private WebElement dropdown_transactionType;

    @FindBy(xpath = "//input[@id='transactionAmount']")
    private WebElement input_amount;

    @FindBy(xpath = "//input[@id='transferAccount']")
    private WebElement input_transferToAccount;
    
    @FindBy(xpath = "//input[@id='transactionDescription']")
    private WebElement input_description;

    @FindBy(xpath = "//button[@onclick='validateAndShowTransactionConfirmation()']")
    private WebElement btn_submit;


    // ===================== ACTION METHODS =====================

    // 1. Transaction Type Select (Deposit, Withdrawal, Transfer)
    public void selectTransactionType(String type) {
        logger.info("Selecting Transaction Type: " + type);
        act.selectByVisibleText(dropdown_transactionType, type);
    }

    // 2. Amount Enter karna
    public void enterAmount(String amount) {
        logger.info("Entering amount: " + amount);
        act.enterText(input_amount, amount);
    }

 // 3. Entered Amount ko Get (Read) karna aur Integer mein convert karna
    public int getEnteredAmount() {
        // Step 1: Input field se String value read karein
        String enteredAmountText = act.getInputValue(input_amount);
        
        // Step 2: Unwanted characters (spaces, commas) ko remove karein
        String cleanAmount = enteredAmountText.replaceAll("[^0-9.]", "");
        
        // Step 3: String ko Integer mein convert karein
        int finalAmount = (int) Double.parseDouble(cleanAmount);
        
        logger.info("Read amount from input field and converted to integer: " + finalAmount);
        return finalAmount;
    }

    // 4. Description Enter karna
    public void enterDescription(String description) {
        logger.info("Entering description: " + description);
        act.enterText(input_description, description);
    }

    // 5. Submit par click karna
    public void clickSubmit() {
        logger.info("Clicking on Submit button");
        act.click(btn_submit);
    }
 // 6. NAYA METHOD: Transfer to Account enter karna (Yeh tabhi call karein jab type "Transfer" ho)
    public void enterTransferToAccount(String accountNumber) {
        logger.info("Entering Transfer To Account: " + accountNumber);
        act.enterText(input_transferToAccount, accountNumber);
    }
 // ===================== ACTION METHODS =====================

    // ... (baaki purane methods)

    // NAYA METHOD: Entered Transfer Account Number ko Read karna
    public String getEnteredTransferAccount() {
        String enteredAccount = act.getInputValue(input_transferToAccount);
        logger.info("Read Transfer to Account from input field: " + enteredAccount);
        return enteredAccount;
    }
}