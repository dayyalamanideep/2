package Testcases;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

public class Baseclass {

	public WebDriver driver;
	public Logger logger ;
	public Properties p;
	@BeforeClass(groups={"Sanity","Smoke","Master"})
	@Parameters({"os","browser"})
	public void Setup(@Optional("windows") String os, @Optional("chrome") String br) throws IOException

{
	 logger = LogManager.getLogger(this.getClass());
	 
	 switch (br.toLowerCase())
	 {
	 case "chrome" : driver=  new ChromeDriver();break;
	 case "edge" :driver = new  EdgeDriver();break;
	 default : System.out.println("invalid broswe name ");return;
	 }
	 //loading properties file
	 FileReader file = new FileReader("./src//test//resources//config.properties");
	 p= new Properties();
	 p.load(file);
	 
driver=  new ChromeDriver();
driver.get(p.getProperty("appurl"));
driver.manage().window().maximize();
driver.manage().deleteAllCookies();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
}
@AfterClass(groups= {"Sanity","Smoke", "Master"})

void TearDown()
{
	//driver.quit();
}
public String Randomstring()
{
	String generatestring =RandomStringUtils.randomAlphabetic(7);
	return generatestring;
}

public String Randomnumber()
{
	String generatenum= RandomStringUtils.randomNumeric(5);
	return generatenum;
}

public String Alpahnumaric()
{
	String generatestring =RandomStringUtils.randomAlphabetic(3);
String generateString	= RandomStringUtils.randomNumeric(3);
return(generatestring+"*"+generateString);
	
}

public String captureScreen(String tname) throws IOException {
    String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());

    TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
    File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);

    String targetFilePath = System.getProperty("user.dir") + "\\screenshot\\" + tname + "_" + timeStamp + ".png";
    File targetFile = new File(targetFilePath);

    // FIX: copy file instead of rename
    org.openqa.selenium.io.FileHandler.copy(sourceFile, targetFile);

    return targetFilePath;
}

}



