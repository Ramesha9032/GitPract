package FacebookPageObject;

import org.openqa.selenium.WebDriver;

public class facebookLandingpage {
	
	public WebDriver driver;
	
	public facebookLandingpage(WebDriver driver){
		this.driver=driver;
	}
	public void getURL() {
		driver.get("https://www.facebook.com/?stype=lo&flo=1&deoia=1&jlou=Affa-0XNogE_kOQ8cypO-l4C89_mRaxs3gWm0y1SvQxRg7OG0OiY0VIiZbxv_1zMhaZ9Ss5-gOk2EHGFM1OaG92Rb_5TKdicFcdc5jJR_pHNPA&smuh=22391&lh=Ac9JCUMbZyrwSaePrlU");
	}

}
