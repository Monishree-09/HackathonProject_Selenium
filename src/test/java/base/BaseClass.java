package base;



import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class BaseClass {
	 public String strBrowserType;
	    public WebDriver driver;
	    public String testName;
	    public Logger logger = LogManager.getLogger(this.getClass());

	    @BeforeMethod
	    @Parameters({"Browser", "URL", "Title"})
	    public void setUp(Method method, String Browser, String URL, String title) {
	        Test annotation = method.getAnnotation(Test.class);
	        if (annotation != null) {
	            testName = annotation.testName();
	        }
	        logger.info("********** Starting Test: {} **********", testName);
	        setBrowserTypeAs(Browser);
	        driver=initializeBrowser(URL);
	        driver.findElement(By.xpath("//span[@id='prof_icon']")).click();
	        logger.info("[SETUP] Browser={} | URL={} | Test={}", Browser, URL, testName);
	    }

	    //1. Set the Browser to the type of Browser sent
	    public void setBrowserTypeAs(String strBrowserType) {
	        this.strBrowserType = strBrowserType;
	    }

	    //2. Setting up driver for Browsers
	    private WebDriver driverFactory() {
	        switch (strBrowserType) {
	            case "CHROME":
	                driver = new ChromeDriver();
	                return driver;
	            case "EDGE":
	                driver = new EdgeDriver();
	                return driver;
	            default:
	                throw new IllegalArgumentException("Browser not supported");
	        }
	    }

	    //4. Quit the browser
	    @AfterMethod
	    public void driverTearDown() {
	        if (driver != null) {
	            driver.quit();
	        }
	    }

	    //3. Launch URL using driver and return the driver
	    public WebDriver initializeBrowser(String strURL) {
	        driver = driverFactory();
	        driver.get(strURL);

	        driver.manage().window().maximize();
	        return driver;
	    }

	    public static void CaptureScreenshots(WebDriver driver,String path) throws IOException {
	        //Step 1: Take Screenshot Interface Declared
	        TakesScreenshot ts=(TakesScreenshot) driver;
	        //Step 2: Save that Screenshot inside a file so we are setting OutputType as File which can be JPG,JPEG,PNG OR PDF
	        File Sourcefile=ts.getScreenshotAs(OutputType.FILE);
	        //Step 3:Store that file in Target File
	        File targetFile = new File(System.getProperty("user.dir")+path);
	        //Step 4: Copy that sourceFile into targetFile
	        FileUtils.copyFile(Sourcefile,targetFile);

	    }
}
