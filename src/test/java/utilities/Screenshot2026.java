package utilities;

import java.io.File;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.FileHandler;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import testCases.BaseClassTest;



	public class Screenshot2026 extends BaseClassTest {

	    public String captureScreen(String tname) throws IOException {

	        String timeStamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());

	        File folder = new File(System.getProperty("user.dir") + "\\screenshots");
	        if (!folder.exists()) {
	            folder.mkdirs();
	        }

	        TakesScreenshot ts = (TakesScreenshot) driver;
	        File sourceFile = ts.getScreenshotAs(OutputType.FILE);

	        String targetFilePath = System.getProperty("user.dir")
	                + "\\screenshots\\"
	                + tname + "_" + timeStamp + ".png";

	        File targetFile = new File(targetFilePath);

	        org.openqa.selenium.io.FileHandler.copy(sourceFile, targetFile);

	        return targetFilePath;
	    }
	
	}