package tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import com.StarAgile.bStackDemo.Pages.CartPage;
import com.StarAgile.bStackDemo.Pages.LoginPage;
import com.StarAgile.bStackDemo.Pages.ProductPage;
import com.StarAgile.bStackDemo.Utils.BaseTest;
import com.StarAgile.bStackDemo.Utils.WebDriverFactory;

public class AddToCartTest extends BaseTest{

	
	//WebDriver driver = WebDriverFactory.getDriver();
	//private String userNamecopy;
	//private String passWordcopy;
	private String productNamecopy;
	
	@Test(dataProvider="OnlySingleProductName",dataProviderClass=TestData.class)
	public void TC_004_Add_single_item_to_cart(String userName,String passWord,String productName)
	{
		//this.userNamecopy=userName;
		//this.passWordcopy=passWord;
		this.productNamecopy=productName;
		LoginPage loginpage_obj=new LoginPage();
		//loginpage_obj.clicksigninbutton();
		loginpage_obj.enterUserName(userName);
		loginpage_obj.enterPassword(passWord);
		loginpage_obj.clickLoginButton();
		ProductPage productpage_obj = new ProductPage();
		productpage_obj.clickAddToCartButton(productName);
		loginpage_obj.clicklogoutbutton();
		
	}

	@Test(dataProvider="multipleproductadd",dataProviderClass=TestData.class)
	public void TC_005_Add_multiple_items_to_cart_and_verify_cart_count(String userName,String passWord,
																		String productname1,String productname2,String noofproducts)
	{
		LoginPage loginpage_obj=new LoginPage();
		
		loginpage_obj.enterUserName(userName);
		loginpage_obj.enterPassword(passWord);
		loginpage_obj.clickLoginButton();
		ProductPage productpage_obj = new ProductPage();
		productpage_obj.clickAddToCartButton(productname1);
		productpage_obj.clickAddToCartButton(productname2);
		CartPage checkoutpage_obj = new CartPage();
		checkoutpage_obj.verifycheckoutquantity(noofproducts);
		loginpage_obj.clicklogoutbutton();
	}
	
	@Test(dataProvider="OnlySingleProductName",dataProviderClass=TestData.class)
	public void TC_006_Remove_item_from_cart(String userName,String passWord,String productName)
	{
		LoginPage loginpage_obj=new LoginPage();
		loginpage_obj.enterUserName(userName);
		loginpage_obj.enterPassword(passWord);
		loginpage_obj.clickLoginButton();
		ProductPage productpage_obj = new ProductPage();
		productpage_obj.clickAddToCartButton(productName);
		CartPage checkoutpage_obj = new CartPage();
		checkoutpage_obj.removeaddedproduct(productName);
		checkoutpage_obj.verifycheckoutcontainerempty();
	}
}
