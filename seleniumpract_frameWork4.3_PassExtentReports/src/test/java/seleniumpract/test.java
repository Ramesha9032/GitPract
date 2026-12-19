package seleniumpract;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Selenium.TestComponent.BaseTest;
import io.github.bonigarcia.wdm.WebDriverManager;
import seleniumpract_PageObject.CartPage;
import seleniumpract_PageObject.CheckoutPage;
import seleniumpract_PageObject.ConfirmationPage;
import seleniumpract_PageObject.Landing_Page;
import seleniumpract_PageObject.OrderPage;
import seleniumpract_PageObject.Product_catlog;

import org.openqa.selenium.chrome.ChromeOptions;

import static org.junit.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import org.openqa.selenium.interactions.Actions;


public class test extends BaseTest {
	//String productName = "ZARA COAT 3";
	//public static void main(String[] args) throws InterruptedException {
	@Test (dataProvider="getData",groups= {"Purchase"})
	public void TestMethod(HashMap<String,String>  input ) throws IOException, InterruptedException {
		Product_catlog Product_catlog = LandingPage.loginApplication(input.get("email"), input.get("password"));
List<WebElement> products= Product_catlog.getProductList();
Product_catlog.addProductToCart(input.get("product"));
driver.manage().window().maximize();
CartPage cartPage = Product_catlog.goToCartPage(); 
Boolean match = cartPage.VerifyProductDisplay(input.get("product"));
Assert.assertTrue(match);
CheckoutPage checkoutPage = cartPage.goToCheckout();
checkoutPage.selectCountry("india");
JavascriptExecutor js = (JavascriptExecutor) driver;
js.executeScript("document.body.style.zoom='80%'");
Thread.sleep(20);
ConfirmationPage confirmationPage = checkoutPage.submitOrder();
Thread.sleep(10);
String confirmMessage = confirmationPage.getConfirmationMessage();
Assert.assertTrue(confirmMessage.equalsIgnoreCase("Thankyou for the order."));
//driver.close(); //we removed due to @beformethod in base class

}
	@Test(dependsOnMethods= {"TestMethod"})
	public void OrderHistoryTest() {
		Product_catlog Product_catlog = LandingPage.loginApplication("ramesha.simha32@gmail.com", "Qatest@9032");
		OrderPage orderpage = Product_catlog.goToOrdersPage();
		//Assert.assertTrue(orderpage.VerifyOrderDisplay(productName));
		
	}
	
	public String getScreenshot(String testCaseName) throws IOException {
	TakesScreenshot ts =	(TakesScreenshot)driver;
	File source = ts.getScreenshotAs(OutputType.FILE);
	File file = new File(System.getProperty("user.dir")+"//reports//"+testCaseName+".png");
	FileUtils.copyFile(source, file);
	return System.getProperty("user.dir")+"//reports//"+testCaseName+".png";
	}
	//Extent Report
	
	@DataProvider //Object accepts any kind of data type (int or string etc)
	public Object[][] getData() throws IOException {
		/*HashMap<String, String> map = new HashMap();
		map.put("email", "ramesha.simha32@gmail.com");
		map.put("password", "Qatest@9032");
		map.put("product", "ZARA COAT 3");
		
		HashMap<String,String> map1=new HashMap();
		map1.put("email", "ramesha.np9032@gmail.com");
		map1.put("password", "Qatest9032!");
		map1.put("product", "ADIDAS ORIGINAL");*/
		
		List<HashMap<String,String>> data = getJsondatetoMap(System.getProperty("user.dir") + "/src/test/java/Test/data/purchaseorder.json");
		return new Object[][] {{data.get(0)}, {data.get(1)}};
		//return new Object[][] {{map}};
	}
}
