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

import io.github.bonigarcia.wdm.WebDriverManager;
import seleniumpract_PageObject.CartPage;
import seleniumpract_PageObject.CheckoutPage;
import seleniumpract_PageObject.ConfirmationPage;
import seleniumpract_PageObject.Landing_Page;
import seleniumpract_PageObject.Product_catlog;

import org.openqa.selenium.chrome.ChromeOptions;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.interactions.Actions;

public class test {
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		String productName = "ZARA COAT 3";
WebDriverManager.chromedriver().setup();
WebDriver driver=new ChromeDriver();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
//driver.get("https://rahulshettyacademy.com/client/");  LandingPage -> public void gotoURL()
Landing_Page LandingPage = new Landing_Page(driver);//all the argument captured in contractor 
/* created in landing page class so not required 
 driver.findElement(By.id("userEmail")).sendKeys("ramesha.simha32@gmail.com");
 driver.findElement(By.id("userPassword")).sendKeys("Qatest@9032");
driver.findElement(By.id("login")).click();
*/
LandingPage.gotoURL();
Product_catlog Product_catlog = LandingPage.loginApplication("ramesha.simha32@gmail.com", "Qatest@9032");
//Product_catlog Product_catlog = new Product_catlog(driver); object created in landing_page class (line-40)
List<WebElement> products= Product_catlog.getProductList();
Product_catlog.addProductToCart(productName);
//WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5)); used in ObstractComponent class
//wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));used in ObstractComponent class
//List<WebElement> products= driver.findElements(By.cssSelector(".mb-3"));
driver.manage().window().maximize();
//WebElement prod = products.stream().filter(product -> //44-24 lines are covered in Product_catlog.getProductByNam
//product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
//prod.findElement(By.cssSelector(".card-body button:last-of-type")).click(); line is covered in Product_catlog.addProductToCart()
//wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container"))); line is covered in Product_catlog.addProductToCart()
//wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating")))); line is covered in Product_catlog.addProductToCart()
CartPage cartPage = Product_catlog.goToCartPage(); 
//driver.findElement(By.cssSelector("[routerlink*='cart']")).click(); used in ObstractComponent.goToCartPage
//CartPage cartPage=new CartPage(driver); object created in ObstractComponent class (line-34)
Boolean match = cartPage.VerifyProductDisplay(productName);
//List <WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3")); line 56 & 57 are covered in CartPage class
//Boolean match= cartProducts.stream().anyMatch(cartProduct-> cartProduct.getText().equalsIgnoreCase(productName));
Assert.assertTrue(match);
CheckoutPage checkoutPage = cartPage.goToCheckout();
//driver.findElement(By.cssSelector(".totalRow button")).click();
/*below lines covered in CheckoutPage.selectCountry(
Actions a = new Actions(driver);*/
checkoutPage.selectCountry("india");
/*
a.sendKeys(driver.findElement(By.cssSelector("[placeholder = 'Select Country']")), "india").build().perform();
wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));

driver.findElement(By.xpath("((//button[contains(@class,'ta-item')])[2])")).click(); */
/* below lines covered in CheckoutPage.submitOrder()
JavascriptExecutor js = (JavascriptExecutor) driver;
js.executeScript("window.scrollBy(0, 500)");*/
JavascriptExecutor js = (JavascriptExecutor) driver;
js.executeScript("document.body.style.zoom='80%'");
Thread.sleep(20);
ConfirmationPage confirmationPage = checkoutPage.submitOrder();
//driver.findElement(By.cssSelector(".action__submit")).click();
Thread.sleep(10);


//driver.findElement(By.cssSelector(".btnn.action__submit.ng-star-inserted")).click();
//assertion should be in test not in pageobject methods
//String confirmMessage = driver.findElement(By.cssSelector(".hero-primary")).getText();
String confirmMessage = confirmationPage.getConfirmationMessage();
Assert.assertTrue(confirmMessage.equalsIgnoreCase("Thankyou for the order."));
driver.close();

}
	
}
