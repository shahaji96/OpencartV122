package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.HomePage;
import pageObject.LoginPage;
import pageObject.MyAccount;
import testBase.TestBaseClass;

public class TC002_LoginTest extends TestBaseClass {

	@Test(groups={"Sanity","Master"})
	public void verifyLogin() {
		logger.info("**Starting TC002_LoginTest application****");
		
		try
		{
		//HomePage
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();
		hp.clickLogin();
		
		//Loginpage
		LoginPage lp = new LoginPage(driver);
		lp.setEmailId(prop.getProperty("Email"));
		lp.setPassword(prop.getProperty("password"));
		lp.clickLoginBtn();
		
		//AccountPage
		MyAccount mp= new MyAccount(driver);
		boolean targetPage=mp.isMyPageAccountExist();
		
		//Assert.assertEquals(targetPage, true,"LoginFail");
		Assert.assertTrue(targetPage); //Assert.assertEquals(targetPage, true,"LoginFail");
		}
		catch(Exception e)
		{
			Assert.fail();
		}
		logger.info("**Finishing TC002_LoginTest application****");
		
	}

}
