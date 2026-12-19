package seleniumpract.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import seleniumpract.Testcomponent.BaseTest;
import seleniumpract_PageObject.CartPage;
import seleniumpract_PageObject.Landing_Page;
import seleniumpract_PageObject.product_catlog;

import org.openqa.selenium.chrome.ChromeOptions;

import java.io.IOException;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.interactions.Actions;

public class test extends BaseTest {
	
	@Test
	public void submitOrder() throws InterruptedException, IOException {
//public static void main(String[] args) throws InterruptedException { - not required we will testNG annotation
		// TODO Auto-generated method stub
		String productName = "ZARA COAT 3";
		Landing_Page landingPage= lunchapplication();
/* Below line will remove due to base class creation
WebDriverManager.chromedriver().setup();
WebDriver driver=new ChromeDriver();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
driver.manage().window().maximize();*/
/*Below line will remove due to base class creation
Landing_Page LandingPage = new Landing_Page(driver);//all the argument captured in contractor 
LandingPage.gotoURL();*/
product_catlog Product_catlog = landingPage.loginApplication("ramesha.simha32@gmail.com", "Qatest@9032");	//returm landingpage form base class	
//Product_catlog Product_catlog = new Product_catlog(driver);

List<WebElement> products = Product_catlog.getProductList();
//List<WebElement> products= Product_catlog.getProductList();
Product_catlog.addProductToCart(productName);
Product_catlog.goToCartPage();
CartPage cartPage=new CartPage(driver);
Boolean match = cartPage.VerifyProductDisplay(productName);
Assert.assertTrue(match);
cartPage.goToCheckout();
Actions a = new Actions(driver);
a.sendKeys(driver.findElement(By.cssSelector("[placeholder = 'Select Country']")), "india").build().perform();
driver.findElement(By.xpath("((//button[contains(@class,'ta-item')])[2])")).click();
JavascriptExecutor js = (JavascriptExecutor) driver;
js.executeScript("document.body.style.zoom='80%'");
driver.findElement(By.cssSelector(".btnn.action__submit.ng-star-inserted")).click();
String confirmMessage = driver.findElement(By.cssSelector(".hero-primary")).getText();
Assert.assertTrue(confirmMessage.equalsIgnoreCase("Thankyou for the order."));
driver.close();

}
	
}
