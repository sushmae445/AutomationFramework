package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import Ulities.DataProviderTest;
import pages.LoginPage;

public class LoginDatadriverTest extends BaseTest {
	@Test(dataProvider="LoginData",dataProviderClass=DataProviderTest.class,groups="Datadriven" )
	public void verifyValidTitle(String username,String password,String exp)
	{
	LoginPage lp=new LoginPage(driver);
	lp.login(username,password);
	
	if(exp.equalsIgnoreCase("valid"))
	{
		if(!driver.getPageSource().contains("invalid credentials"))
		{
	      Assert.assertTrue(true);
		}
		else
		{
			Assert.assertTrue(false);
		}
	}
	else if(exp.equalsIgnoreCase("invalid"))
	{
		if(driver.getPageSource().contains("invalid credentials"))
		{
			Assert.assertTrue(true);
	    }
		else
		{
			Assert.assertTrue(false);}
		}
	}
}
