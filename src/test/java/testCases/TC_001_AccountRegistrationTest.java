package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC_001_AccountRegistrationTest extends BaseClass
{

	@Test(groups = {"Regression","Master"})
	public void RegistationTestCase()
	{
		
		logger.info("***** Starting TC001_AccountRegistrationTest  ****");
		logger.debug("This is a debug log message");
		try 
		{
			HomePage hp = new HomePage(driver);
			
			logger.info("Clicked on MyAccount Link.. ");
			hp.clickMyAccount();
			
			logger.info("Clicked on Register Link.. ");
			hp.clickRegister();
			
			
			logger.info("Providing customer details...");
			AccountRegistationPage acr = new AccountRegistationPage(driver);
			acr.setFirstName(generateRandomString().toUpperCase());
			acr.setLastName(generateRandomString().toUpperCase());
			acr.setEmail(generateRandomAlphaNumaric() + "@gmail.com");
			acr.setTeliphone(generateRandomNumber());
			
			String password = generateRandomAlphaNumaric();
			acr.setPassword(password);
			acr.setConfirmPassword(password);
			
			acr.setPrivacyCheckbox();
			acr.clickContinueButton();
			
			logger.info("Validating expected message..");
			Assert.assertEquals(acr.getConfirmationMsg(), "Your Account Has Been Created!");
			logger.info("Test passed");
		}
		catch (Exception e)
		{
			logger.error("Test failed: " + e.getMessage());
			Assert.fail("Test failed: " + e.getMessage());
		} 
		finally 
		{
			logger.info("***** Finished TC001_AccountRegistrationTest *****");
		}
		
	}
}
