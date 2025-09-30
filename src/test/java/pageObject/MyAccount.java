package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccount extends BasePage{
	
	//Constructor
	public MyAccount(WebDriver driver) 
	{
		super(driver);
		
	}
	
	//Locator
	@FindBy(xpath="//h2[normalize-space()='My Account']")  //Verify Heading
	WebElement msgHeading;
	
	@FindBy(xpath="//a[@class='list-group-item'][normalize-space()='Logout']")  //added in steps 6
	WebElement linklogout;
	
	
	//Action Method
	public boolean isMyPageAccountExist() 
	{
		
		try 
		{
			return(msgHeading.isDisplayed());
		}
		catch(Exception e) 
		{
			return false;
		}
	}
	
	public void clickLogout() 
	{
		linklogout.click();
	}
	

}
