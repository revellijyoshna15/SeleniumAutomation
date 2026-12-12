package testCases;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_002_LoginTest extends BaseClass
{
	@Test(groups = {"Sanity","Master"})
	public void verify_login() throws InterruptedException
	{	
		logger.info("**** Starting TC_002_LoginTest  ****");
		logger.debug("capturing application debug logs....");

		try
		{
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();
		Thread.sleep(3000);
		logger.info("clicked on myaccount link on the home page..");

		hp.clickLogin();
		Thread.sleep(3000);
		logger.info("clicked on login link under myaccount..");

		
		LoginPage lp = new LoginPage(driver);
		logger.info("Entering valid email and password..");

		lp.setEmail(p.getProperty("email"));
		Thread.sleep(3000);
		lp.setPassword(p.getProperty("password"));
		Thread.sleep(3000);
		lp.clickLogin(); //Login button
		Thread.sleep(3000);
		logger.info("clicked on login button..");

		
		MyAccountPage macc = new MyAccountPage(driver);
		boolean targetPage = macc.isMyAccountPageExists();
		
		Assert.assertEquals(targetPage, true ,"Login failed");
		}
		catch(Exception e)
		{
			Assert.fail();
		}
		logger.info("**** Finished TC_002_LoginTest  ****");

		

	}
	
	
	
}
