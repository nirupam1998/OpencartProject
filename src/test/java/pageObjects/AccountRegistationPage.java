package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistationPage extends BasePage
{

	public AccountRegistationPage(WebDriver driver) 
	{
		super(driver);		
	}
	
	@FindBy(xpath="//input[@id='input-firstname']") WebElement txt_FirstName;
	@FindBy(xpath="//input[@id='input-lastname']") WebElement txt_LastName;
	
	@FindBy(xpath="//input[@id='input-email']") WebElement txt_email;
	@FindBy(xpath="//input[@id='input-telephone']") WebElement txt_teliphone;
	@FindBy(xpath="//input[@id='input-password']") WebElement txt_password;
	@FindBy(xpath="//input[@id='input-confirm']") WebElement txt_confirmPassword;
	@FindBy(xpath="//input[@name='agree']") WebElement chkbox_privacy;
	@FindBy(xpath="//input[@value='Continue']") WebElement  btn_continue;
	@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']") WebElement msgConfirmation; //After Successful login message
	
	public void setFirstName(String fname)
	{
		txt_FirstName.sendKeys(fname);
	}
	
	public void setLastName(String lname)
	{
		txt_LastName.sendKeys(lname);
	}
	
	public void setEmail(String email)
	{
		txt_email.sendKeys(email);
	}
	public void setTeliphone(String teliphone)
	{
		txt_teliphone.sendKeys(teliphone);
	}
	public void setPassword(String password)
	{
		txt_password.sendKeys(password);
	}
	public void setConfirmPassword(String password)
	{
		txt_confirmPassword.sendKeys(password);
	}
	public void setPrivacyCheckbox()
	{
		chkbox_privacy.click();
	}
	public void clickContinueButton()
	{
		btn_continue.click();
	}
	
	public String getConfirmationMsg() 
	{
		try 
		{
			return (msgConfirmation.getText());
		} 
		catch (Exception e) 
		{
			return (e.getMessage());
		}

	}
}
