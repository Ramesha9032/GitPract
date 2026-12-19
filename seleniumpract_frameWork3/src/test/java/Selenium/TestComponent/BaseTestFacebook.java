package Selenium.TestComponent;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTestFacebook {

	public void intializefacebookdriver() throws IOException {
		
		Properties prop = new Properties();
		FileInputStream fis= new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\java\\Selenium\\resources\\FaceBookbrowser.properties");
		prop.load(fis);
		String browser = prop.getProperty("browser");
		if(browser.contains("chrome")) {
			WebDriverManager.chromedriver().setup();
			WebDriver driver=new ChromeDriver();
			}
		else if (browser.contains("edge")){
			WebDriverManager.edgedriver().setup();
			WebDriver driver=new EdgeDriver();
		}
		else if(browser.contains("firFox")) {
			WebDriverManager.firefoxdriver().setup();
			WebDriver driver=new FirefoxDriver();
		}
			
		}
	}

