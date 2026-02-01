package com.StarAgile.bStackDemo.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import com.StarAgile.bStackDemo.Utils.WaitUtil;
import com.StarAgile.bStackDemo.Utils.WebDriverFactory;

public class CartPage {
	
	WebDriver driver = WebDriverFactory.getDriver();
	
	private static By checkoutwindowopen = By.xpath("//span[@class='bag bag--float-cart-closed']");
	private static By closecheckoutbutton = By.xpath("//div[@class='float-cart__close-btn' and contains(text(),'X')]");
	String selectedProduct="//div[@class='float-cart__shelf-container'][.//p[@class='title' and normalize-space(text()),'%s']]";
	String checkoutquantity ="//span[@class='bag__quantity' and contains(text(),'%s')]";
	String selectedProductdeletebut="//div[@class='float-cart__shelf-container']"+
									"[.//p[@class='title' and normalize-space(text())='%s']]"+
									"//div[@class='shelf-item__del']";
	By checkoutcontaineremptymsg = By.xpath("//div[@class='float-cart__shelf-container']"+
									"[.//p[@class='shelf-empty' and normalize-space(text())='Add some products in the bag']]");
	private static By checkoutbutton = By.xpath("//div[@class='buy-btn' and contains(text(),'Checkout')]");
	
	public void verifyCart(String productName)
	{
		String selectedproduct=String.format(selectedProduct, productName);
		By selectedProduct = By.xpath(selectedproduct);
		WebElement product = WaitUtil.waitVisibility(driver, selectedProduct, 10);
        Assert.assertTrue(product.isDisplayed(),"Selected Product "+productName+" is not in cart !");
	}
	
	
	public void verifycheckoutquantity(String noofaddedqualtity)
	{
		String dynamicxpath = String.format(checkoutquantity, noofaddedqualtity);
		By checkoutquantity = By.xpath(dynamicxpath);
		String checkoutquantityno=WaitUtil.waitVisibility(driver, checkoutquantity, 10).getText().trim();
		Assert.assertEquals(checkoutquantityno,noofaddedqualtity,"Chechout Quantity Mismatch with added quantity !");
	}
	
	public void removeaddedproduct(String productName)
	{
		String dynamicxpath = String.format(selectedProductdeletebut, productName);
		By productdeletebutton = By.xpath(dynamicxpath);
		WaitUtil.waitClickable(driver, productdeletebutton, 10).click();
	}
	public void verifycheckoutcontainerempty()
	{
		String actualresult = WaitUtil.waitVisibility(driver, checkoutcontaineremptymsg, 10).getText().replace("\n", " ").trim();
		Assert.assertEquals(actualresult,"Add some products in the bag :)","Empty Cart msg mismatch");
	}
	
	public void clickcheckOutProducttobuy()
	{
		WaitUtil.waitClickable(driver, checkoutbutton, 10).click();
	}
}
