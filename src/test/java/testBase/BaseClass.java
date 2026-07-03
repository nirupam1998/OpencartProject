package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class BaseClass 
{
	public static WebDriver driver;
	public Logger logger;
	public Properties p;
	
	@BeforeClass(groups = {"Regression","Sanity","Master","DataProvider"})
	@Parameters({"os","browser"})
	public void setUp(String os,String br) throws IOException
	{
		//Loading config.properties
		FileReader file = new FileReader(".//src//test//resources//config.properties");
		p = new Properties();
		p.load(file);
		
		
		
		logger=LogManager.getLogger(this.getClass());//Log4j
		
		switch(br.toLowerCase())
		{
			case "chrome" : driver = new ChromeDriver(); break;
			case "edge" : driver = new EdgeDriver(); break;
			default: System.out.println("Invalid Browser....!!!"); return;
		}
		
		
		
		driver.manage().deleteAllCookies();
		driver.get(p.getProperty("URL")); // URL=https://tutorialsninja.com/demo/ --> config.properties
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	@AfterClass(groups = {"Regression","Sanity","Master"})
	public void tearDown()
	{
		driver.close();
	}
	
	public String generateRandomString()
	{
		
		String generatedString =
		        RandomStringUtils.secure().nextAlphabetic(5);
		return generatedString;
	}
	
	public String generateRandomAlphaNumaric()
	{
		return RandomStringUtils.secure().nextAlphanumeric(8);
	}
	
	public String generateRandomNumber() 
	{
	    return RandomStringUtils.secure().nextNumeric(10);
	}
	
	public String captureScreen(String tname) throws IOException {

		String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
				
		TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
		File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
		
		String targetFilePath=System.getProperty("user.dir")+"\\screenshots\\" + tname + "_" + timeStamp + ".png";
		File targetFile=new File(targetFilePath);
		
		sourceFile.renameTo(targetFile);
			
		return targetFilePath;

	}
	
}
