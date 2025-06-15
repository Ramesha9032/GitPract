package seleniumpract_PageObject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


import ObstractComp.ObstractComponent;

public class OrderPage extends ObstractComponent{
	WebDriver driver;
	
	@FindBy(css=".totalRow butto")
	WebElement CheckoutEle;
	
	@FindBy(css= "tr td:nth-child(3)")
	private List<WebElement> productNames;
	
	public OrderPage (WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
		//List <WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));
		//Boolean match= cartProducts.stream().anyMatch(cartProduct-> cartProduct.getText().equalsIgnoreCase(productName));
		//Assert.assertTrue(match);
		//driver.findElement(By.cssSelector(".totalRow button")).click();
		
	public Boolean VerifyOrderDisplay(String productName) {
		
		Boolean match= productNames.stream().anyMatch(Product-> Product.getText().equalsIgnoreCase(productName));
		return match;
	}
	
	public CheckoutPage goToCheckout() {
		CheckoutEle.click();
		return new CheckoutPage(driver);
	}

}
