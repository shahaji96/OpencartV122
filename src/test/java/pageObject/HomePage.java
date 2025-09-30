package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {
	
	//Constructor
	public HomePage(WebDriver driver) {
		
		super(driver);
	}
	
	//Locators
	@FindBy(xpath="//a[@title='My Account']")
	WebElement click_myacc_btn;
	
	@FindBy(xpath="//ul[@class='dropdown-menu dropdown-menu-right']//a[normalize-space()='Register']")
	WebElement click_reg_btn;
	
	@FindBy(linkText= "Login")
	WebElement linklogin;
	
	//Action Methods
	public void clickMyAccount() {
		click_myacc_btn.click();
	}
	
	public void clickRegister() {
		click_reg_btn.click();
	}
	
	public void clickLogin() {
		linklogin.click();
	}
	
	
}
