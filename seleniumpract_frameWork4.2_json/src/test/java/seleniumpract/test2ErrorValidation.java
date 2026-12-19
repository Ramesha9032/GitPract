package seleniumpract;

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

import Selenium.TestComponent.BaseTest;
import io.github.bonigarcia.wdm.WebDriverManager;
import seleniumpract_PageObject.CartPage;
import seleniumpract_PageObject.CheckoutPage;
import seleniumpract_PageObject.ConfirmationPage;
import seleniumpract_PageObject.Landing_Page;
import seleniumpract_PageObject.Product_catlog;

import org.openqa.selenium.chrome.ChromeOptions;

import java.io.IOException;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.interactions.Actions;


public class test2ErrorValidation extends BaseTest {
	//public static void main(String[] args) throws InterruptedException {
	@Test(groups = {"ErrorHandling"})
	public void LoginErrorValidation() throws IOException, InterruptedException {
		// TODO Auto-generated method stub
		String productName = "ZARA COAT 3";
		//Landing_Page LandingPage = launchApplication(); // will get error if not changed above main method to static//we removed due to @beformethod in base class
//Not required Product_catlog Product_catlog = LandingPage.loginApplication("ramesha.simha32@gmail.com", "Qatest@9032");
		LandingPage.loginApplication("ramesha.simha32@gl.com", "Qatest@9032");
Assert.assertEquals("Incorrect email or password.", LandingPage.getErrormessage());

	}
@Test
public void ProductErrorValidation() throws IOException, InterruptedException {
	// TODO Auto-generated method stub
	String productName = "ZARA COAT 3";
	//Landing_Page LandingPage = launchApplication(); // will get error if not changed above main method to static//we removed due to @beformethod in base class
Product_catlog Product_catlog = LandingPage.loginApplication("ramesha.simha32@gmail.com", "Qatest@9032");
//Product_catlog Product_catlog = new Product_catlog(driver); object created in landing_page class (line-40)
List<WebElement> products= Product_catlog.getProductList();
Product_catlog.addProductToCart(productName);
driver.manage().window().maximize();
CartPage cartPage = Product_catlog.goToCartPage(); 
//Boolean match = cartPage.VerifyProductDisplay(productName);
Boolean match = cartPage.VerifyProductDisplay("ZARA COAT 33");
Assert.assertFalse(match);


}


	}
	

