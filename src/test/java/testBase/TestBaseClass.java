package testBase;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
public class TestBaseClass {
	
   public static WebDriver driver;
   public Logger logger;
   public Properties prop;
	
   @BeforeClass(groups= {"Sanity","Regression","Master"})
   @Parameters({"os","browser"})
   public void setUp(String os, String br) throws IOException {
       
       // Load config file
       FileInputStream file= new FileInputStream("C:\\Users\\DELL\\eclipse-workspace\\OpencartV122\\src\\test\\resources\\config.properties");
       prop = new Properties();
       prop.load(file);

       logger = LogManager.getLogger(this.getClass());

       switch(br.toLowerCase()) {
           case "chrome"  : driver = new ChromeDriver(); break;
           case "edge"    : driver = new EdgeDriver(); break;
           case "firefox" : driver = new FirefoxDriver(); break;
           default : 
               System.out.println("Invalid browser name.."); 
               return;
       }

       driver.manage().deleteAllCookies(); 
       driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
       driver.manage().window().maximize();
       driver.get(prop.getProperty("appUrl")); 
   }

   @AfterClass(groups= {"Sanity","Regression","Master"})
   public void tearDown() {
       if(driver != null) {
           driver.quit();   // ✅ closes all browser windows and ends WebDriver session
       }
   }

	public String randomString() {
		String generatedString= RandomStringUtils.randomAlphabetic(5);
		return generatedString;
	}
	
	public String randomNumber() {
		String generatedNumber= RandomStringUtils.randomNumeric(10);
		return generatedNumber;
	}
	
	public String randomAlphanumeric() {
		String generatedString= RandomStringUtils.randomAlphabetic(3);
		String generatedNumber= RandomStringUtils.randomNumeric(4);
		return (generatedString+generatedNumber);
	}
	
	public String captureScreen(String tname) throws IOException {
	    String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
	    TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
	    File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
	    String targetDirectoryPath = System.getProperty("user.dir") + File.separator + "screenshots";
	    File targetDirectory = new File(targetDirectoryPath);

	    // Create the directory if it does not exist
	    if (!targetDirectory.exists()) {
	        targetDirectory.mkdirs();
	    }

	    String targetFilePath = targetDirectoryPath + File.separator + tname + "_" + timeStamp + ".png";
	    File targetFile = new File(targetFilePath);

	    // Use FileUtils.copyFile for a more robust and reliable copy
	    FileUtils.copyFile(sourceFile, targetFile);

	    return targetFilePath;
	}

	

}
