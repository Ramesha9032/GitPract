package seleniumpract.Testcomponent;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import seleniumpract_PageObject.Landing_Page;

public class BaseTest {
	public WebDriver driver;

	public WebDriver initializedriver() throws IOException {
	Properties prop = new Properties();
	FileInputStream fis= new FileInputStream("/seleniumpractFrameWork3/src/main/java/Selenium/resources/Global.properties");
	prop.load(fis);
	String browserName = prop.getProperty("browser");
	
	if(browserName.equalsIgnoreCase("chrome")) {
	WebDriverManager.chromedriver().setup();
	//WebDriver driver=new ChromeDriver();due to public we removed the webdriver
	driver=new ChromeDriver();
	//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	//driver.manage().window().maximize();
	}
	else if (browserName.equalsIgnoreCase("firfox")) {
		//firefox
	}
	
	else if (browserName.equalsIgnoreCase("edge")) {
	    System.setProperty("webdriver.edge.driver", "path of edge.exe");
		driver=new EdgeDriver();
	}
	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	driver.manage().window().maximize();
	return driver;
	
	}
	
	public Landing_Page lunchapplication() throws IOException {
	 driver = initializedriver();
	 Landing_Page LandingPage = new Landing_Page(driver);
	 LandingPage.gotoURL();
	 return LandingPage;
	}
}
