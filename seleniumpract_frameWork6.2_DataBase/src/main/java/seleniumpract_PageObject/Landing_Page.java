package seleniumpract_PageObject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import ObstractComp.ObstractComponent;

public class Landing_Page extends ObstractComponent {
WebDriver driver;

public Landing_Page(WebDriver driver) //WebDriver driver : link bw main class
{
	super(driver);
	this.driver = driver;
	PageFactory.initElements(driver, this); //giving driver lives for @Find factory
}


	//WebElement UserEmail = driver.findElement(By.id("userEmail"));
	//Pagefactory is @FindBy
	@FindBy(id="userEmail")
	WebElement UserEmai;
	
	//driver.findElement(By.id("userPassword"))
	@FindBy(id="userPassword")
	WebElement UserPassword;
	
	//driver.findElement(By.id("login"))
	@FindBy(id="login")
	WebElement Login;
	

	@FindBy(css="[class*='flyInOut']")
	WebElement errorMessage;
	
	public String getErrormessage() {
		waitForElementToAppear(errorMessage);
		return errorMessage.getText();
	}
	
	public Product_catlog loginApplication(String email,String password) {
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		UserEmai.sendKeys(email);
		UserPassword.sendKeys(password);	
		  wait.until(ExpectedConditions.elementToBeClickable(Login));

		    // Optional: scroll into view (useful for headless mode)
		  JavascriptExecutor js = (JavascriptExecutor) driver;
		    js.executeScript("arguments[0].scrollIntoView(true);", Login);
		    js.executeScript("arguments[0].click();", Login);  // use JS click instead of Selenium

	//Below line will create a object in class itself instead main class
		Product_catlog Product_catlog = new Product_catlog(driver);
		return Product_catlog;
	}

	public void gotoURL() {
		driver.get("https://rahulshettyacademy.com/client/");
		
	}
}
