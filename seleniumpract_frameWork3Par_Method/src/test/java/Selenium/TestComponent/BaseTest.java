package Selenium.TestComponent;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;
import seleniumpract_PageObject.Landing_Page;

public class BaseTest {
public WebDriver driver;
public Landing_Page LandingPage;
	public WebDriver intializeDriver() throws IOException {
		Properties prop=new Properties();
		FileInputStream fis =new FileInputStream(System.getProperty("user.dir")+ "//src//main//java//Selenium//resources//GlobalData.properties");
		prop.load(fis);
		String browserName = prop.getProperty("browser");
		if(browserName.equalsIgnoreCase("chrome"))
		{
		WebDriverManager.chromedriver().setup();
	 driver=new ChromeDriver();
		/* put last on script
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.manage().window().maximize(); */
		}
		else if (browserName.equalsIgnoreCase("fireFox")) {
			//firfox
		}
		else if(browserName.equalsIgnoreCase("edge")) {
			//edge
			System.setProperty("WebDriver.edge.driver", "edge.exe");
		 driver = new EdgeDriver();
		}
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.manage().window().maximize();
		return driver;
	}
	@BeforeMethod(alwaysRun = true)
	public Landing_Page launchApplication() throws IOException {
		 driver = intializeDriver();
		 LandingPage = new Landing_Page(driver);
		 LandingPage.gotoURL();
		 return LandingPage;
	}
	
	@AfterMethod(alwaysRun = true)
	public void tearDown() {
		driver.close();
	}
}

