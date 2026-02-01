package tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import com.StarAgile.bStackDemo.Pages.CartPage;
import com.StarAgile.bStackDemo.Pages.CheckoutPage;
import com.StarAgile.bStackDemo.Pages.LoginPage;
import com.StarAgile.bStackDemo.Pages.ProductPage;
import com.StarAgile.bStackDemo.Utils.BaseTest;
import com.StarAgile.bStackDemo.Utils.WebDriverFactory;

public class CheckOutTest extends BaseTest{
	
	//WebDriver driver = WebDriverFactory.getDriver();
	
	@Test(dataProvider="SingleProductName",dataProviderClass=TestData.class)
	public void TC_007_Place_order_with_valid_details(String userName,String passWord,String productName, 
													String firstName, String lastName, String address, String state, String postalCode)
	
	{
		LoginPage loginpage_obj=new LoginPage();
		//loginpage_obj.clicksigninbutton();
		loginpage_obj.enterUserName(userName);
		loginpage_obj.enterPassword(passWord);
		loginpage_obj.clickLoginButton();
		ProductPage productpage_obj = new ProductPage();
		productpage_obj.clickAddToCartButton(productName);
		CartPage cartPage_obj = new CartPage();
		cartPage_obj.clickcheckOutProducttobuy();
		CheckoutPage checkoutPage_obj = new CheckoutPage();
		checkoutPage_obj.fillshippingdetails(firstName, lastName, address, state, postalCode);
		checkoutPage_obj.clicksubmitbutton();
		checkoutPage_obj.verifyshoppingsuccessmsg();
		checkoutPage_obj.clickcontinueshopping();
		loginpage_obj.clicklogoutbutton();
	}
	
	@Test(groups="Negative",dataProviderClass=TestData.class,dataProvider="ValidLoginTestData")
	public void TC_008_Checkout_flow_without_adding_items(String userName, String passWord)
	{
		WebDriver driver = WebDriverFactory.getDriver();
		//WebDriverFactory.getDriver().get("https://bstackdemo.com/");
		//driver.get("https://bstackdemo.com/");
		
		LoginPage loginpage_obj=new LoginPage();
		//loginpage_obj.clicksigninbutton();
		loginpage_obj.enterUserName(userName);
		loginpage_obj.enterPassword(passWord);
		loginpage_obj.clickLoginButton();
		CartPage cartPage_obj = new CartPage();
		cartPage_obj.verifycheckoutcontainerempty();
		
	}

}
