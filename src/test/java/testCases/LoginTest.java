package testCases;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;
import POM.LoginPage;
import testCases.BaseClassTest;
import utilities.ExcelUtility;

public class LoginTest extends BaseClassTest {

	@Test(description = "BANK_LOGIN_01: Verify successful login with valid user credentials")
    public void testLoginFlow() throws IOException {
    	String path = System.getProperty("user.dir") + "/testData/banking.xlsx";
    	ExcelUtility xlutil = new ExcelUtility(path);
        LoginPage loginPage = new LoginPage(driver);

        // 1. Pre-Login Title Validation
        String expectedLoginTitle = "Testers Talk Practice Site"; // Update as per actual
        boolean isTitleCorrect = loginPage.verifyLoginPageTitle(expectedLoginTitle);
        
        Assert.assertTrue(isTitleCorrect, "Login Page title match nahi hua! Actual title tha: " + loginPage.getCurrentTitle());
        System.out.println("Login Page Title Verified Successfully.");

        // 2. Step-by-Step Actions
        loginPage.enterUsername(xlutil.getCellData("Sheet1",1, 0));
        loginPage.enterPassword(xlutil.getCellData("Sheet1",1, 1));
        loginPage.selectAppName("Banking");
     
        loginPage.clickLogin();

        // 3. Post-Login Validation (Jaise Dashboard title check karna ho)
        String expectedDashboardTitle = "Banking Project Demo - Testers Talk"; // Update as per actual
        boolean isDashboardLoaded = loginPage.verifyLoginPageTitle(expectedDashboardTitle);
        
        Assert.assertTrue(isDashboardLoaded, "Dashboard title match nahi hua! Login fail ho sakta hai.");
        System.out.println("Post-Login Title Verified Successfully.");
    }
}