package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class TransactionConfirmationPage extends BasePage {

    // Constructor
    public TransactionConfirmationPage(WebDriver driver) {
        super(driver);
    }

    // ===================== LOCATORS =====================
    
    // Yahan hum relative XPath use kar rahe hain: 
    // "Label dhundo aur uske theek baad wala sibling (value) uthao"
    
    @FindBy(xpath = "//span[@id='confirmType']")
    private WebElement text_transactionType;

    @FindBy(xpath = "//span[@id='confirmAmount']")
    private WebElement text_amount;

    @FindBy(xpath = "//span[@id='confirmDescription']")
    private WebElement text_description;

    @FindBy(xpath = "//span[@id='confirmTransferAccount']")
    private WebElement text_transferToAccount;

    @FindBy(xpath = "//span[@id='confirmCurrentBalance']")
    private WebElement text_currentBalance;

    @FindBy(xpath = "//span[@id='confirmNewBalance']")
    private WebElement text_newBalance;

    // Buttons
    @FindBy(xpath = "//button[@onclick='confirmAndProcessTransaction()']")
    private WebElement btn_confirm;

    @FindBy(xpath = "//button[@onclick='backToTransactionForm()'][normalize-space()='Back']")
    private WebElement btn_back;


    // ===================== ACTION METHODS =====================

    // 1. Transaction Type Fetch Karein
    public String getTransactionType() {
        String type = act.getText(text_transactionType);
        logger.info("Confirmation Page - Transaction Type: " + type);
        return type;
    }

    // 2. Description Fetch Karein
    public String getDescription() {
        String desc = act.getText(text_description);
        logger.info("Confirmation Page - Description: " + desc);
        return desc;
    }

    // 3. Transfer To Account Fetch Karein
    public String getTransferToAccount() {
        String transferAcc = act.getText(text_transferToAccount);
        logger.info("Confirmation Page - Transfer To Account: " + transferAcc);
        return transferAcc;
    }

    // --- NUMERIC VALUES (String to Int Conversion) ---

    // 4. Amount Fetch Karein aur Integer mein convert karein
    public int getAmount() {
        String amountText = act.getText(text_amount);
        String cleanAmount = amountText.replaceAll("[^0-9.]", ""); 
        int amount = (int) Double.parseDouble(cleanAmount);
        logger.info("Confirmation Page - Amount: " + amount);
        return amount;
    }

    // 5. Current Balance Fetch Karein aur Integer mein convert karein
    public int getCurrentBalance() {
        String balanceText = act.getText(text_currentBalance);
        String cleanBalance = balanceText.replaceAll("[^0-9.]", ""); 
        int currentBalance = (int) Double.parseDouble(cleanBalance);
        logger.info("Confirmation Page - Current Balance: " + currentBalance);
        return currentBalance;
    }

    // 6. New Balance After Transaction Fetch Karein aur Integer mein convert karein
    public int getNewBalance() {
        String newBalanceText = act.getText(text_newBalance);
        String cleanNewBalance = newBalanceText.replaceAll("[^0-9.]", ""); 
        int newBalance = (int) Double.parseDouble(cleanNewBalance);
        logger.info("Confirmation Page - New Balance: " + newBalance);
        return newBalance;
    }

    // ================= BUTTON CLICKS =================

    // 7. Confirm Button Click Karein
    public void clickConfirm() {
        logger.info("Clicking on 'Confirm' button");
        act.click(btn_confirm);
    }

    // 8. Back Button Click Karein
    public void clickBack() {
        logger.info("Clicking on 'Back' button");
        act.click(btn_back);
    }
}