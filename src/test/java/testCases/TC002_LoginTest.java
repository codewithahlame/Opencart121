package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass {
	
     
	  @Test ( groups = {"sanity" , "master" })
      public void verifyLogin()
      {    try 
      {
    	  logger.info("Starting TC_002_LoginTest..");
    	  //HomePage
    	  HomePage hp= new HomePage(driver);
    	  hp.ClickMyAccount();
    	  hp.ClickLogin();
    	  
    	  //LoginPage
    	  LoginPage lp= new LoginPage(driver);
    	  lp.setEmail(p.getProperty("email"));
    	  lp.setPassword(p.getProperty("password"));
    	  lp.ClickLogin();
    	  
    	  //MyAccount
    	  MyAccountPage maac= new MyAccountPage(driver);
    	  boolean targetpage=maac.isMyAccountPageExists();
    	  Assert.assertEquals(targetpage, true);
    	  
    	  logger.info("Finished TC_002_LoginTest..");
      } catch ( Exception e)
      {
    	  Assert.fail();
      }
    	  
      }
}
