package testCases;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions; // Yahan import add kiya hai
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClassTest {
    
    // Removed 'static' to support parallel execution in future
    public WebDriver driver; 
    public Properties p;
    
    @Parameters({"browser"})
    @BeforeClass()
    public void setup(String br) throws IOException { // @Parameters se aayi value yahan catch hoti hai
        // 1. Maven surefire plugin se 'configFilePath' system property uthayein
        String configFilePath = System.getProperty("configFilePath", "./src/test/resources/qa.properties");
        // Loading config.properties file
        FileReader file = new FileReader(configFilePath);
        p = new Properties();
        p.load(file);

        // Preference to System property (Maven command) over config.properties
        String browserName = System.getProperty("browser") != null ? System.getProperty("browser") : p.getProperty("browser");
        
        if(browserName.toLowerCase().contains("chrome")) {
            ChromeOptions options = new ChromeOptions();
            
            driver = new ChromeDriver(options);
       
        }
        else if(browserName.equalsIgnoreCase("edge")) {
            
             driver = new EdgeDriver();
        }
        else if(browserName.equalsIgnoreCase("firefox")) {
            
            
            FirefoxOptions firefoxOptions = new FirefoxOptions();
            firefoxOptions.addArguments("--headless");
            
            // 1. Agar path command line se aaye toh wo use karein, nahi toh default standard path
            String firefoxPath = System.getProperty("firefoxPath", "C:\\Program Files\\Mozilla Firefox\\firefox.exe");
            
            // 2. Explicitly set Firefox binary path
            firefoxOptions.setBinary(firefoxPath);
            
            driver = new FirefoxDriver(firefoxOptions);
       }
        else {
            System.out.println("Invalid browser");
            return; // Agar invalid browser hai toh aage badhne ka koi fayda nahi
        }
    
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        // App URL properties file se aa raha hai
        driver.get(p.getProperty("appURL"));
        driver.manage().window().maximize();
    }
    
    @AfterClass()
    public void tearDown() {
        if(driver != null) {
            driver.quit();
        }
    }
}