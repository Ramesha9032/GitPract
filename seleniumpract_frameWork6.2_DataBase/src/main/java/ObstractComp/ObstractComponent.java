package ObstractComp;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import seleniumpract_PageObject.CartPage;
import seleniumpract_PageObject.OrderPage;

public class ObstractComponent {
	WebDriver driver;
	public ObstractComponent(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css ="[routerlink*='cart']")
	WebElement cartHeader;
	
	@FindBy(css = "[routerlink*='myorders']")
	WebElement orderHeader;
	
	//driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
	public void waitForElementToAppear(By FindBy) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));//for driver active give super class in any extened obstractcompanenet
		wait.until(ExpectedConditions.visibilityOfElementLocated(FindBy));
	}
	
	public void waitForElementToAppear(WebElement FindBy) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));//for driver active give super class in any extened obstractcompanenet
		wait.until(ExpectedConditions.visibilityOf(FindBy));
	}
	
	public CartPage goToCartPage() {
		cartHeader.click();
		//driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
		CartPage cartPage=new CartPage(driver);
		return cartPage;
	}
	
	public OrderPage goToOrdersPage() {
		orderHeader.click();
	OrderPage ordePage=new OrderPage(driver);
	return ordePage;
	}
	/* 
	public void waitForElementToDisappear(WebElement ele) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.invisibilityOf(ele));
		
		 Or    */
	
	public void waitForElementToDisappear(WebElement ele) throws InterruptedException {
		Thread.sleep(1000);
		//WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		//wait.until(SExpectedConditions.invisibilityOf(ele));
		
	}
}
