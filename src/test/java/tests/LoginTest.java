package tests;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Ulities.ExtentRepoatUtility;
import pages.LoginPage;


@Listeners(ExtentRepoatUtility.class)
public class LoginTest extends BaseTest {
	
	@Test(priority=1,groups="Sanity")
	public void verifyValidTitle()
	{
	LoginPage lp=new LoginPage(driver);
	lp.login(p.getProperty("username"),p.getProperty("password"));
	String title=driver.getTitle();
	Assert.assertTrue(title.contains("OrangeHRM"));
   
	}
	/*
	 * @Test(priority=2) public void verifyInvalidTitle() { LoginPage lp=new
	 * LoginPage(driver); lp.login("Admin","sdsdf");
	 * Assert.assertFalse(driver.getPageSource().contains("Invalid credentials"));
	 * 
	 * }
	 */

}
