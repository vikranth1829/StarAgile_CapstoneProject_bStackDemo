package com.StarAgile.bStackDemo.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import com.StarAgile.bStackDemo.Utils.WaitUtil;
import com.StarAgile.bStackDemo.Utils.WebDriverFactory;

public class CheckoutPage {
	
	WebDriver driver = WebDriverFactory.getDriver();
	
	By firstNamelocator = By.id("firstNameInput");
	By lastNamelocator = By.id("lastNameInput");
	By addresslocator = By.id("addressLine1Input");
	By statelocator = By.id("provinceInput");
	By postalCodelocator = By.id("postCodeInput");
	By submitbuttonlocator = By.id("checkout-shipping-continue");
	By confirmationmsglocator = By.id("confirmation-message");
	By ordernumberlocator = By.xpath("//div[contains(normalize-space(.),'Your order number is')]/strong");
	By continueshoppingbutton = By.xpath("//*[@id=\"checkout-app\"]/div/div/div/div/a/button");
	
	public void fillshippingdetails(String firstName, String lastName, String address, String state, String postalCode)
	{
		WaitUtil.waitVisibility(driver, firstNamelocator, 10).sendKeys(firstName);
		WaitUtil.waitVisibility(driver, lastNamelocator, 10).sendKeys(lastName);
		WaitUtil.waitVisibility(driver, addresslocator, 10).sendKeys(address);
		WaitUtil.waitVisibility(driver, statelocator, 10).sendKeys(state);
		WaitUtil.waitClickable(driver, postalCodelocator, 10).sendKeys(postalCode);
		WaitUtil.waitClickable(driver, submitbuttonlocator, 10).click();
	}
	
	public void clicksubmitbutton()
	{
		WaitUtil.waitClickable(driver, submitbuttonlocator, 10).click();
	}
	
	public void verifyshoppingsuccessmsg()
	{
		String successmsg = WaitUtil.waitVisibility(driver, confirmationmsglocator, 10).getText().trim();
		Assert.assertEquals(successmsg,"Your Order has been successfully placed.","Shopping success message is mismatch!");
	}

	public void gettheordernumber()
	{
		String ordernumber = WaitUtil.waitVisibility(driver, ordernumberlocator, 10).getText().trim();
		Assert.assertFalse(ordernumber.isEmpty(),"Order number is not generated !");
	}

	public void clickcontinueshopping()
	{
		WaitUtil.waitClickable(driver, continueshoppingbutton, 10).click();
	}
}
