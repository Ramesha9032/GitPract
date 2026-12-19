package seleniumpract;

import org.openqa.selenium.chrome.ChromeDriver;

import FacebookPageObject.facebookLandingpage;
import Selenium.TestComponent.BaseTestFacebook;

import org.openqa.selenium.WebDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class FaceBooktest extends BaseTestFacebook {

	public static WebDriver driver;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//WebDriverManager.chromedriver().setup();
		//WebDriver driver = new ChromeDriver();
		facebookLandingpage facebook = new facebookLandingpage(driver);
		//driver.get("https://www.facebook.com/?stype=lo&flo=1&deoia=1&jlou=Affa-0XNogE_kOQ8cypO-l4C89_mRaxs3gWm0y1SvQxRg7OG0OiY0VIiZbxv_1zMhaZ9Ss5-gOk2EHGFM1OaG92Rb_5TKdicFcdc5jJR_pHNPA&smuh=22391&lh=Ac9JCUMbZyrwSaePrlU");
		facebook.getURL();
	}

}
