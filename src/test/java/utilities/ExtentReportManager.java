package utilities;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import testCases.BaseClassTest; // Aapka BaseClass import karein

public class ExtentReportManager implements ITestListener {
    
    public ExtentSparkReporter sparkReporter;
    public ExtentReports extent;
    public ExtentTest test;

    @Override
    public void onStart(ITestContext testContext) {
        // 1. Report File Name Setup with Timestamp
        String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
        String repName = "Test-Report-" + timeStamp + ".html";
        String reportPath = System.getProperty("user.dir") + "\\reports\\" + repName;

        // 2. Extent Spark Reporter Setup
        sparkReporter = new ExtentSparkReporter(reportPath);
        sparkReporter.config().setDocumentTitle("Banking Application Automation Report");
        sparkReporter.config().setReportName("Functional Testing Execution");
        sparkReporter.config().setTheme(Theme.DARK);

        // 3. ExtentReports Object & Dynamic System Information
        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);

        // Command line / Jenkins se dynamic read karega (-Denv=DEV / -Dbrowser=firefox)
        String environment = System.getProperty("env", "QA").toUpperCase(); 
        String browser = System.getProperty("browser", "chrome").toUpperCase();

        extent.setSystemInfo("Application", "Banking App");
        extent.setSystemInfo("Environment", environment);
        extent.setSystemInfo("Browser", browser);
        extent.setSystemInfo("User Name", System.getProperty("user.name"));
        extent.setSystemInfo("OS", System.getProperty("os.name"));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        // Description hai toh wo show hoga (e.g. "bank10"), warna Test Method ka naam
        String testName = (result.getMethod().getDescription() != null) 
                            ? result.getMethod().getDescription() 
                            : result.getName();

        test = extent.createTest(testName);
        test.log(Status.PASS, "Test Case Passed: " + result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String testName = (result.getMethod().getDescription() != null) 
                            ? result.getMethod().getDescription() 
                            : result.getName();

        test = extent.createTest(testName);
        test.log(Status.FAIL, "Test Case Failed: " + result.getName());
        test.log(Status.INFO, "Failure Reason: " + result.getThrowable().getMessage());

        // Dynamic Screenshot Capture & Attachment
        try {
            String imgPath = BaseClass.captureScreen(result.getName());
            test.addScreenCaptureFromPath(imgPath);
        } catch (Exception e) {
            System.out.println("Screenshot attach karne mein fail hua: " + e.getMessage());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        String testName = (result.getMethod().getDescription() != null) 
                            ? result.getMethod().getDescription() 
                            : result.getName();

        test = extent.createTest(testName);
        test.log(Status.SKIP, "Test Case Skipped: " + result.getName());
        test.log(Status.INFO, result.getThrowable().getMessage());
    }

    @Override
    public void onFinish(ITestContext testContext) {
        // Report compile karna (Jenkins safe, no Desktop.browse GUI call)
        extent.flush();
    }
}