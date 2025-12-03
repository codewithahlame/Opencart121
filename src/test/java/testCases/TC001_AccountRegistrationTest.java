package testCases;

import org.apache.commons.lang3.RandomStringUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass {
	
	

	
	@Test ( groups= { "regression" , "master" })
	public void verify_Account_Registration() 
	{
		
		logger.info("Starting TC001_AccountRegistrationTest..");
		
		try
		{
		HomePage hp = new HomePage(driver);
		hp.ClickMyAccount();
		hp.ClickRegister();
		
		AccountRegistrationPage regpage = new AccountRegistrationPage(driver);
		
		regpage.setFirstName("Ahlam");
		regpage.setLastName("Sbai");
		regpage.setEmail(randomeString()+"@gmail.com");
		regpage.setPhone(randomNumber());
		
		
		regpage.setPwd("123456");
		regpage.SetConfirmPwd("123456");
		
		regpage.setPrivacyPolicy();
		regpage.ClickContinue();
		
		
		String confirmationMsg=regpage.getConfirmationMsg();
		
		Assert.assertEquals(confirmationMsg, "Your Account Has Been Created!");
		
	} catch ( Exception e)
		{
		  logger.error("Test Failed..");
		  logger.debug("Debug logs..");
		  Assert.fail();
		}
		
		logger.info("Finished TC001_AccountRegistrationTest..");
	}
		
		
		public String randomeString()
		{ 
			String generatedstring=RandomStringUtils.randomAlphabetic(5); 
			return generatedstring; 
			} 
		
		public String randomNumber() 
		{ 
			String generatednum=RandomStringUtils.randomNumeric(10);
		return generatednum;
		
		}
		
		
	}
	

	


