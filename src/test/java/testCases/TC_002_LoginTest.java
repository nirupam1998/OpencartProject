package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC_002_LoginTest extends BaseClass
{
	@Test(groups = {"Sanity","Master"})
	public void loginFunctionality()
	{
		logger.info("*** Starting Login ****");
		try
		{
			//Home Page
			HomePage hp = new HomePage(driver);
			hp.clickMyAccount();
			hp.clickLogin();
			
			//Login Page
			LoginPage lp = new LoginPage(driver);
			lp.setEmail(p.getProperty("email"));
			lp.setPassword(p.getProperty("password"));
			lp.clickButton();
			
			//My Account page
			MyAccountPage myacc = new MyAccountPage(driver);
			Assert.assertEquals(myacc.isMyAccountPageExists(), true, "Log in Failed");
			myacc.clickLogout();
		}
		catch(Exception e)
		{
			Assert.fail();
		}
		
		
		logger.info("*** Login Finished ****");
		
	}
	
}
