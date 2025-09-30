package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {
	
	public LoginPage(WebDriver driver) {
		
		super(driver);
}
	
		//Locator
		@FindBy(xpath="//input[@id='input-email']")
		WebElement txtEmailId;
	
		@FindBy(xpath="//input[@id='input-password']")
		WebElement txtPassword;
	
		@FindBy(xpath="//input[@value='Login']")
		WebElement clickLoginbtn;
	
		//ActionMethod
		
		public void setEmailId(String email) {
			txtEmailId.sendKeys(email);
		}
		
		public void setPassword(String passwrd) {
			txtPassword.sendKeys(passwrd);
		}
		
		public void clickLoginBtn() {
			clickLoginbtn.click();
		}

}
