package testCases;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

public class BaseClassTest {
    
    // Ab driver ko 'static' rakhne ki bilkul zaroorat nahi hai
    public WebDriver driver; 
    public Properties p;
    
    @Parameters({"browser"})
    @BeforeClass
    public void setup(@Optional("chrome") String br) throws IOException {
        
        String configFilePath = System.getProperty("configFilePath", "./src/test/resources/qa.properties");
        File configFile = new File(configFilePath);
        
        p = new Properties();
        if (configFile.exists()) {
            try (FileReader file = new FileReader(configFile)) {
                p.load(file);
            }
        }

        String browserName;
        if (System.getProperty("browser") != null && !System.getProperty("browser").isEmpty()) {
            browserName = System.getProperty("browser");
        } else if (br != null && !br.isEmpty()) {
            browserName = br;
        } else {
            browserName = p.getProperty("browser", "chrome");
        }

        if (browserName.equalsIgnoreCase("chrome")) {
            ChromeOptions options = new ChromeOptions();
            driver = new ChromeDriver(options);
        } else if (browserName.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        } else if (browserName.equalsIgnoreCase("firefox")) {
            FirefoxOptions firefoxOptions = new FirefoxOptions();
            firefoxOptions.addArguments("--headless");
            driver = new FirefoxDriver(firefoxOptions);
        } else {
            throw new IllegalArgumentException("Invalid browser name: " + browserName);
        }
    
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        String appUrl = p.getProperty("appURL");
        if (appUrl != null && !appUrl.isEmpty()) {
            driver.get(appUrl);
        }
        
        driver.manage().window().maximize();
    }
    
    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    // Screenshot capture method directly inside BaseClassTest
    public String captureScreen(String tname) throws IOException {
        String timeStamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());

        String folderPath = System.getProperty("user.dir") + "/screenshots";
        File folder = new File(folderPath);
        if (!folder.exists()) {
            folder.mkdirs();
        }

        TakesScreenshot ts = (TakesScreenshot) driver;
        File sourceFile = ts.getScreenshotAs(OutputType.FILE);

        String targetFilePath = folderPath + "/" + tname + "_" + timeStamp + ".png";
        File targetFile = new File(targetFilePath);

        FileHandler.copy(sourceFile, targetFile);

        return targetFilePath;
    }
}