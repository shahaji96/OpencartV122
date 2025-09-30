package testCases;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageObject.AccountRegistrationPage;
import pageObject.HomePage;
import testBase.TestBaseClass;

public class TC001_AccountRegistrationTest extends TestBaseClass {
	
 @Test(groups={"Regression","Master"})
	public void verifyAccountReg() {
	 
		logger.info("****Started>TC001_AccountRegistrationPage*****");
	 try {
		HomePage hp= new HomePage(driver);
		hp.clickMyAccount();
		logger.info("CLick on my account link");
		hp.clickRegister();
		logger.info("CLick on register link");
		
		AccountRegistrationPage repage= new AccountRegistrationPage(driver);
		logger.info("Providing customer details");
		repage.setFirstname(randomString().toUpperCase());
		repage.setLastname(randomString().toUpperCase());
		repage.setEmail(randomString()+"@gmail.com");
		repage.setTelephone(randomNumber());
		
		String password= randomAlphanumeric();
		repage.setPassword(password);
		repage.setConfirmPassword(password);
		
		repage.selectChkbox();
		repage.clickcontinue();
		String msg=repage.getConfirmMsg();
		logger.info("Validating expectation message..");
		Assert.assertEquals(msg, "Your Account Has Been Created!");
	 	}
	 	catch(Exception e)
	 	{
		 logger.error("Test Failed");
		 logger.debug("Debug logs");
		 Assert.fail();
	 	}
	 
	 logger.info("****Finished>TC001_AccountRegistrationPage*****");
		
	}
	
	

}
