package testBase;

import java.io.File;
import java.util.Date;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;

import java.io.FileInputStream;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {
	
	public static WebDriver driver;
	public Logger logger;
	public Properties p;
	
	@Parameters({"os" , "browser"})
	@BeforeClass(groups= {"sanity", "regression", "master"})
	public void setUp(String os, String br) throws IOException
	{
		
	    //loading config.properties file
		
		FileInputStream file = new FileInputStream("src/test/resources/config.properties");
		p=new Properties();
		p.load(file);
		
		
		
		logger = LogManager.getLogger(this.getClass());
		
		if(p.getProperty("execution_env").equalsIgnoreCase("remote"))
		{
		    DesiredCapabilities capabilities= new DesiredCapabilities();
		     
		    //os
		    if(os.equalsIgnoreCase("mac"))
		    {
		        capabilities.setPlatform(Platform.MAC);
		    } 
		    else if(os.equalsIgnoreCase("windows"))
		    {
		        capabilities.setPlatform(Platform.WIN11);
		    } 
		    else 
		    {
		        System.out.println("no matching os!");
		        return;
		    }
		    
		    //browser
		    switch(br.toLowerCase())
		    {
		        case "chrome" : capabilities.setBrowserName("chrome"); break;
		        case "edge" : capabilities.setBrowserName("edge"); break;
		        case "safari" : capabilities.setBrowserName("safari"); break;
		        default : System.out.println("no matching browser!"); return;
		    }
		    
		    driver = new RemoteWebDriver(new URL("http://127.0.0.1:4444/wd/hub"), capabilities);
		}
		else if(p.getProperty("execution_env").equalsIgnoreCase("local"))
		{
		    switch( br.toLowerCase())
		    {
		        case "chrome" : driver = new ChromeDriver(); break;
		        case "edge" : driver = new EdgeDriver(); break;
		        case "firefox" : driver = new FirefoxDriver(); break;
		        case "safari" : driver = new SafariDriver(); break;
		        default : System.out.println("Invalid browser name.."); return;
		    }
		}
		else
		{
		    System.out.println("Invalid execution_env! Use 'local' or 'remote'.");
		    return;
		}

		// common setup
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(p.getProperty("appUrl"));
		driver.manage().window().maximize();


	}
	
	
	
	@AfterClass(groups={"sanity","regression","master"})
	public void tearDown()
	{
		driver.quit();
	}
	
	public static String captureScreen(String tname) throws IOException {
	    String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
	    
	    // Ensure screenshots folder exists
	    String targetDirPath = System.getProperty("user.dir") + "/screenshots/";
	    File targetDir = new File(targetDirPath);
	    if (!targetDir.exists()) {
	        targetDir.mkdirs(); // create folder including parent directories if missing
	    }

	    // Take screenshot
	    TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
	    File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);

	    // Set target file path
	    String targetFilePath = targetDirPath + tname + "_" + timeStamp + ".png";
	    File targetFile = new File(targetFilePath);

	    // Copy file
	    sourceFile.renameTo(targetFile);

	    return targetFilePath;
	}

	

}
