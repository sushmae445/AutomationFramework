package pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;



public class LoginPage extends Base {
	
	public LoginPage(WebDriver driver)
	{
		super(driver);
	}
	 

	@FindBy(name="username")
	WebElement userName;
	@FindBy(name="password")
    WebElement password ;
	@FindBy(xpath="//button[@type='submit']")
    WebElement login ;


	public void login(String user,String pass) {
		userName.sendKeys(user);
		password.sendKeys(pass);
		login.click();
	}
	


}

