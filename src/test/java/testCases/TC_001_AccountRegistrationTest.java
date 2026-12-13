
package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;
//updated comment 
public class TC_001_AccountRegistrationTest extends BaseClass
{
	
    @Test(groups = {"Regression", "Master"})
    public void verify_account_registration() 
    {
    	try {

        // Create HomePage object
    	logger.info("!!!!!starting of TC001_AccountRegistrationTest!!!!!");;
        HomePage hp = new HomePage(driver);

        hp.clickMyAccount();
    	Thread.sleep(2000);
    	logger.info("Clicked on MyAccount");
    	

        hp.clickRegister();
    	Thread.sleep(2000);
    	logger.info("Clicked on Registration");

        // Create AccountRegistrationPage object
        AccountRegistrationPage regpage =
                new AccountRegistrationPage(driver);

        // Enter registration details
        regpage.setFirstName(randomString().toUpperCase());
    	Thread.sleep(2000);


        regpage.setLastName(randomString().toUpperCase());
    	Thread.sleep(2000);


        regpage.setEmail(randomString() + "@gmail.com");
    	Thread.sleep(2000);


        regpage.setPassword(randomAlphaNumeric());
    	Thread.sleep(2000);


        regpage.setSubscribeBtn();
    	Thread.sleep(2000);


        regpage.setPrivacyPolicy();
    	Thread.sleep(2000);


        regpage.clickContinue();
    	Thread.sleep(2000);


        // Capture confirmation message
        String confmsg = regpage.getConfirmationMsg();
    	Thread.sleep(2000);

        // Validate confirmation message
		Assert.assertEquals(confmsg, "Your Account Has Been Created!", "Confirmation message mismatch");
		logger.info("Test passed");
    	Thread.sleep(1000);

    	}
    	catch(Exception e)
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

/*package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;


public class TC_001_AccountRegistrationTest extends BaseClass
{
	@Test
	public void verify_account_registration() 
	{
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();
		hp.clickRegister();

		AccountRegistrationPage regpage = new AccountRegistrationPage(driver);
		regpage.setFirstName(randomeString().toUpperCase());
		regpage.setLastName(randomeString().toUpperCase());
		regpage.setEmail(randomString()+"@gmail.com");
		regpage.setPassword(randomAlphaNumeric());
		regpage.setSubsctibebtn();
		regpage.setPrivacyPolicy();
		regpage.clickContinue();
		String confmsg = regpage.getConfirmationMsg();
		Assert.assertEquals(confmsg, "Your Account Has Been Created!");
	}

}*/

