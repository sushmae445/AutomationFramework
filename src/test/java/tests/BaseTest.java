package tests;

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
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

public class BaseTest {

public static WebDriver driver;
public Properties p;

@BeforeClass(groups={"Sanity"})
@Parameters({"os","browser"})
 public void setUp(String os,String br) throws IOException
 {
	
	FileReader file=new FileReader(".//src//test//resources//config.properties");
	p=new Properties();
	p.load(file);


	switch(br.toLowerCase())
	{
	case "chrome":driver=new ChromeDriver();break;
	case "edge" : driver=new EdgeDriver(); break;
	case "firefox" : driver=new FirefoxDriver(); break;
	default: System.out.println("Invalid browser...");
	return;
	}


	//https://demo.opencart.com
	driver.get(p.getProperty("appUrl"));
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(100));
 }

@AfterClass(groups={"Sanity"})
 public void tesrDown()
 {
	driver.close();
 }
	 public String randomString()
	 {
		 String randomALpha= RandomStringUtils.randomAlphabetic(5);
		 return randomALpha;
	 }
	 public String randomNumeric()
	 {
		 String randomNumber= RandomStringUtils.randomNumeric(5);
		 return randomNumber;
	 }
public String captureScreenshot(String tname)
{
	String timestamp=new SimpleDateFormat("dd.MM.yyyy.hh.mm.ss").format(new Date());
	TakesScreenshot ts=(TakesScreenshot)driver;
	File Src=ts.getScreenshotAs(OutputType.FILE);
	String targetfilepath=System.getProperty("User.dir")+".\\Screenshots\\"+tname+"_"+timestamp;
	File targetfile=new File(targetfilepath);
	Src.renameTo(targetfile);
	return targetfilepath;
	
}


}
