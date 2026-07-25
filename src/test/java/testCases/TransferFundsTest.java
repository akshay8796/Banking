package testCases;

import java.io.IOException;
import org.testng.Assert;
import org.testng.annotations.Test;

import POM.HomePage;
import POM.LoginPage;
import POM.QuickTransactionPage;
import POM.TransactionConfirmationPage;
import utilities.ExcelUtility;

public class TransferFundsTest extends BaseClassTest {

	@Test(description = "BANK_10: Verify Transfer Funds Transaction Flow")
    public void testTransferTransactionFlow() throws IOException {
        
        // ==========================================
        // 1. DATA PREPARATION
        // ==========================================
        String path = System.getProperty("user.dir") + "/testData/banking.xlsx";
        ExcelUtility xlutil = new ExcelUtility(path);
        
        // Transaction Test Data
        String transactionType = "Transfer";
        String targetAccount = "451789236123";
        String amountToTransferStr = "5000"; 
        int amountToTransferInt = 5000; // Math calculation ke liye
        String description = "transfer";

        // ==========================================
        // 2. LOGIN PROCESS
        // ==========================================
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername(xlutil.getCellData("Sheet1", 1, 0));
        loginPage.enterPassword(xlutil.getCellData("Sheet1", 1, 1));
        loginPage.selectAppName("Banking");
        loginPage.clickLogin();
        
        System.out.println("Login successful, moving to Home Page.");

        // ==========================================
        // 3. HOME PAGE - FETCH INITIAL BALANCE
        // ==========================================
        HomePage homePage = new HomePage(driver);
        
     // Expected Data (Yeh aap Excel se bhi read kar sakte hain)
        String expectedAccountNumber = "1234567890"; // Apne actual account number se replace karein
        String expectedAccountHolder = "Testers Talk User";  // Apne actual account holder name se replace karein
        String expectedAccountType = "Savings Account";     // Jo type aap select karna chahte hain
        
        // a. Account Number Validate Karein
        String actualAccountNumber = homePage.getAccountNumber();
        Assert.assertEquals(actualAccountNumber, expectedAccountNumber, "Home Page: Account Number mismatch!");
        
        // b. Account Holder Name Validate Karein
        String actualAccountHolder = homePage.getAccountHolderName();
        Assert.assertEquals(actualAccountHolder, expectedAccountHolder, "Home Page: Account Holder Name mismatch!");
        
        // c. Account Type Select Karein (Agar dropdown se select karna zaroori hai transaction ke liye)
        homePage.selectAccountType(expectedAccountType);
        
        System.out.println("Home Page details (Account Number & Holder) validated successfully.");

        // d. Transaction se pehle ka actual balance nikal liya
        int initialBalance = homePage.getAccountBalance();
        System.out.println("Initial Balance before transaction: " + initialBalance);
        
        // e. Sab validate hone ke baad, next page par jane ke liye click kiya
        homePage.clickQuickTransactionsMenu();

        // ==========================================
        // 4. QUICK TRANSACTION PAGE - FILL DETAILS
        // ==========================================
        QuickTransactionPage txnPage = new QuickTransactionPage(driver);
        
        txnPage.selectTransactionType(transactionType);
        
        // Dynamic field: Transfer to Account
        if(transactionType.equalsIgnoreCase("Transfer")) {
            txnPage.enterTransferToAccount(targetAccount);
        }
        
        txnPage.enterAmount(amountToTransferStr);
        txnPage.enterDescription(description);
        
        // Submit click karte hi confirmation page aayega
        txnPage.clickSubmit();
        System.out.println("Transaction submitted, moving to Confirmation Page.");

        // ==========================================
        // 5. TRANSACTION CONFIRMATION PAGE - VALIDATIONS
        // ==========================================
        TransactionConfirmationPage confirmPage = new TransactionConfirmationPage(driver);
        
        // a. Validate Transaction Type
        Assert.assertEquals(confirmPage.getTransactionType(), transactionType, "Transaction Type mismatch!");
        
        // b. Validate Transfer To Account
        Assert.assertEquals(confirmPage.getTransferToAccount(), targetAccount, "Target Account mismatch!");
        
        // c. Validate Amount
        Assert.assertEquals(confirmPage.getAmount(), amountToTransferInt, "Transfer Amount mismatch!");
        
        // d. Validate Description
        Assert.assertEquals(confirmPage.getDescription(), description, "Description mismatch!");
        
        // e. Validate Current Balance (Yeh transaction se pehle wale initial balance ke barabar hona chahiye)
        Assert.assertEquals(confirmPage.getCurrentBalance(), initialBalance, "Current Balance on confirmation page is wrong!");
        
        // f. CALCULATE & VALIDATE NEW BALANCE AFTER TRANSACTION
        // Logic: Naya Balance = Purana Balance - Transfer Amount
        int expectedNewBalance = initialBalance - amountToTransferInt;
        int actualNewBalanceOnScreen = confirmPage.getNewBalance();
        
        Assert.assertEquals(actualNewBalanceOnScreen, expectedNewBalance, "Math Error: New Balance calculation is incorrect on UI!");
        
        System.out.println("All validations passed successfully! The math is correct: " + initialBalance + " - " + amountToTransferInt + " = " + actualNewBalanceOnScreen);
        
        // Optional: End mein Confirm button click karke process khatam karein
        // confirmPage.clickConfirm();
    }
}