package qsp.elorus.generic;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

public class basetest {
	/* All the constants are defined */
	public static final String UserDir = System.getProperty("user.dir");
	public static final String ChromeKey = "webdriver.chrome.driver";
	public static final String GeckoKey = "webdriver.gecko.driver";
	public static final String EdgeKey = "webdriver.edge.driver";
	
	public static final String ChromeValue = UserDir + "\\drivers\\chromedriver.exe";
	public static final String GeckoValue = UserDir + "\\drivers\\geckodriver.exe";
	public static final String EdgeValue = UserDir + "\\drivers\\msedgedriver.exe";
	
	public static final String ExcelPath = UserDir + "\\data\\ElorusData.xlsx";
	public static final String PropertyPath = UserDir + "\\data\\ElorusData.properties";
	
	public WebDriver driver;
	
	public Properties prop;
	public static webActionUtil actionUtil;
	/* sets te path for drivers */
	@BeforeClass
	public void setPat()
	{
		try {
			FileInputStream fin = new FileInputStream(PropertyPath);
			prop = new Properties();
			prop.load(fin);
			}
		catch(Exception e) 
		{
			
		}
		System.setProperty(ChromeKey, ChromeValue);
		System.setProperty(GeckoKey, GeckoValue);
		System.setProperty(EdgeKey, EdgeValue);
	}
	/* Launces the browser and fetches the test url */
	@Parameters("BrowserName")
	@BeforeMethod
	public void launchBrowser(String bn) {
		
		if(bn.equalsIgnoreCase("Chrome")) {
			driver = new ChromeDriver();
		}
		else if(bn.equalsIgnoreCase("Firefox")) {
			driver = new FirefoxDriver();
		}
		else if(bn.equalsIgnoreCase("Edge")) {
			driver = new EdgeDriver();
		}
		actionUtil = new webActionUtil(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.manage().window().maximize();
		driver.get(prop.getProperty("url"));
	}
	/* close the browser */
	@AfterMethod
	public void CloseBrowser() {
		driver.quit();
	}
}

