package seleniumpract_PageObject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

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
	
	public product_catlog loginApplication(String email,String password) {
		UserEmai.sendKeys(email);
		UserPassword.sendKeys(password);	
		Login.click();
		return Landing_Pag;
		
	
	
	//Landing_Page LandingPage = new Landing_Page(driver);
	}

	public void gotoURL() {
		driver.get("https://rahulshettyacademy.com/client/");
		
	}
}
