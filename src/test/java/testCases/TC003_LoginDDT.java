package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

/*Data is valid - login success - test pass - logout
   * data is valid - login failed - test fail
   * 
   * data is invalid - login success -test fail -logout
   * data is invalid - login failed- test pass
   */
public class TC003_LoginDDT extends BaseClass{
	
	@Test(dataProvider="LoginData" , dataProviderClass=DataProviders.class, groups="datadriven") // getting data provider from a different class
	public void verify_login(String email, String pwd, String exp)
	{
		logger.info("****  Starting TC003_LoginDDT ****");
		try {
      //HomePage
  	  HomePage hp= new HomePage(driver);
  	  hp.ClickMyAccount();
  	  hp.ClickLogin();
  	  
  	  //LoginPage
  	  LoginPage lp= new LoginPage(driver);
  	  lp.setEmail(email);
  	  lp.setPassword(pwd);
  	  lp.ClickLogin();
  	  
  	  //MyAccount
  	  MyAccountPage maac= new MyAccountPage(driver);
  	  boolean targetpage=maac.isMyAccountPageExists();
  	  Assert.assertEquals(targetpage, true);
  	  
		if(exp.equalsIgnoreCase("valid"))
		{
			if(targetpage==true)
			{
				Assert.assertTrue(true);
				maac.LogOut();
			}
			else {
				Assert.assertTrue(false);
			}
		}
		if( exp.equalsIgnoreCase("Invalid"))
		{
			if(targetpage==true)
			{
				maac.LogOut();
				Assert.assertTrue(false);
			} else {
				Assert.assertTrue(true);
			}
		}
		} catch ( Exception e) {
			
			Assert.fail();
		}
		
		
		logger.info("**** Finished TC003_LoginDDT Test **** ");
	}
	
	
	

}
