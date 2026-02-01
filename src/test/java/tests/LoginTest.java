package tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import com.StarAgile.bStackDemo.Pages.LoginPage;
import com.StarAgile.bStackDemo.Pages.ProductPage;
import com.StarAgile.bStackDemo.Utils.BaseTest;
import com.StarAgile.bStackDemo.Utils.WebDriverFactory;

public class LoginTest extends BaseTest{

	//WebDriver driver = WebDriverFactory.getDriver();
	
	@Test(dataProvider="ValidLoginTestData",dataProviderClass=TestData.class)
	public void TC_001_Login_with_valid_credentials(String userName,String passWord)
	{
		LoginPage loginpage_obj=new LoginPage();
		loginpage_obj.enterUserName(userName);
		loginpage_obj.enterPassword(passWord);
		loginpage_obj.clickLoginButton();
		ProductPage productpage_obj = new ProductPage();
		productpage_obj.verifysuccesfullLogin(userName);
		loginpage_obj.clicklogoutbutton();
	}	
	
	@Test(dataProvider="InvalidUsernameLoginTestData",dataProviderClass=TestData.class)
	public void TC_002_Login_with_invalid_credentials(String userName, String passWord)
	{
		LoginPage loginpage_obj = new LoginPage();
		loginpage_obj.enterUserName(userName);
		loginpage_obj.enterPassword(passWord);
		loginpage_obj.clickLoginButton();
		loginpage_obj.verifyInvalidUserName();
	}
	
	@Test
	public void TC_003_Login_with_empty_username_password()
	{
		LoginPage loginpage_obj=new LoginPage();
		loginpage_obj.clickLoginButton();
		loginpage_obj.verifyInvalidUserName();
	}

}
