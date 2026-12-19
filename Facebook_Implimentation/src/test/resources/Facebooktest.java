import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Facebooktest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub


			 WebDriverManager.chromedriver().setup();
			 WebDriver driver = new ChromeDriver();
			 driver.get("https://www.facebook.com/home.php");
		
	

}
