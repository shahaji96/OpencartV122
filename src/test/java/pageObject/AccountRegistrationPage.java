package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage {
	
	//Constructor
	public AccountRegistrationPage(WebDriver driver){
		super(driver);
	}

        //Locator
        @FindBy(xpath="//input[@id='input-firstname']")
		WebElement txtfirstname;
		
		@FindBy(xpath="//input[@id='input-lastname']")
		WebElement txtlastname;
		
		@FindBy(xpath="//input[@id='input-email']")
		WebElement txtemail;
		
		@FindBy(xpath="//input[@id='input-telephone']")
		WebElement txttelephone;
		
		@FindBy(xpath="//input[@id='input-password']")
		WebElement txtpassword;
		
		@FindBy(xpath="//input[@id='input-confirm']")
		WebElement txtconfirmpassword;
		
		@FindBy(xpath="//input[@name='agree']")
		WebElement chkpolicy;
		
		@FindBy(xpath="//input[@value='Continue']")
		WebElement btncontinue;
		
		@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']")
		 WebElement msgConfirmation;
		
		//Action Method
		public void setFirstname(String fstname) {
			txtfirstname.sendKeys(fstname);
		}
		
		public void setLastname(String lstname) {
			txtlastname.sendKeys(lstname);
		}
		
		public void setEmail(String email) {
			txtemail.sendKeys(email);
		}
		
		public void setTelephone(String tel) {
			txttelephone.sendKeys(tel);
		}
		
		public void setPassword(String pswd) {
			txtpassword.sendKeys(pswd);
		}
		
		public void setConfirmPassword(String confirpswd) {
			txtconfirmpassword.sendKeys(confirpswd);
		}
		
		public void selectChkbox() {
			chkpolicy.click();
		}
		
		public void clickcontinue() {
			btncontinue.click();
		}
		
		public String getConfirmMsg() {
			try 
			{
				return(msgConfirmation.getText());
			} catch (Exception e)
			{
				return (e.getMessage());
			}
		}
}
