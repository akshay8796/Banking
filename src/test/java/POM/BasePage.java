package POM;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import utilities.ActionDriver;

public class BasePage {

    protected WebDriver driver;

    protected Logger logger;
    protected ActionDriver act;

    public BasePage(WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(driver, this);

        logger = LogManager.getLogger(this.getClass());
        
        this.act = new ActionDriver(driver);
        logger.info("BasePage initialized successfully");

    }
}
